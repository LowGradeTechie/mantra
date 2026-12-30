package org.mantra.reader.storage;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.concurrent.*;
import org.mantra.domain.data.*;

public class StoreDispatcherTest {
    @Test public void reservationPriorityAndStaleWriter() throws Exception {
        StoreDispatcher queue = new StoreDispatcher();
        CountDownLatch started = new CountDownLatch(1), release = new CountDownLatch(1);
        ScopeAuthority root = new ScopeAuthority();
        ScopeCapability c = root.issue(ScopeCapability.Kind.PRIVATE);
        StringBuffer log = new StringBuffer();
        try {
            queue.submit(c,true,true,() -> { started.countDown(); release.await(); return StoreResult.ok(c,1,0); });
            assertTrue(started.await(3,TimeUnit.SECONDS));
            Callable<StoreResult<Integer>> task = () -> { log.append('b'); return StoreResult.ok(c,1,0); };
            for (int i=0;i<28;i++) queue.submit(c,true,true,task);
            assertEquals(StoreResult.Code.RETRYABLE,queue.submit(c,true,true,task).get().code);
            Future<?> canceled = queue.submit(c,true,false,task);
            assertTrue(canceled.cancel(false));
            Future<StoreResult<Integer>> stale = queue.submit(c,true,false,() -> root.fenced(c,task));
            queue.submit(c,true,false,() -> { log.append('u'); return StoreResult.ok(c,1,0); });
            Future<?> end = queue.submit(c,true,false,task);
            assertEquals(StoreResult.Code.RETRYABLE,queue.submit(c,true,false,task).get().code);
            root.revoke(c);
            release.countDown();
            end.get(3,TimeUnit.SECONDS);
            assertEquals(StoreResult.Code.DENIED,stale.get().code);
            assertEquals('u',log.charAt(0));
        } finally { release.countDown(); queue.close(); }
    }

    @Test public void boundedReadersAndBackgroundSlice() throws Exception {
        StoreDispatcher.Budget slice = new StoreDispatcher.Budget();
        int rows = 0;
        while (slice.next()) rows++;
        assertTrue(rows <= 200);
        StoreDispatcher.Budget expired = new StoreDispatcher.Budget();
        Thread.sleep(30);
        assertFalse(expired.next());
        ScopeAuthority root = new ScopeAuthority();
        ScopeCapability cap = root.issue(ScopeCapability.Kind.ORDINARY);
        CountDownLatch reading = new CountDownLatch(2), done = new CountDownLatch(1);
        try (StoreDispatcher queue = new StoreDispatcher()) {
            Callable<StoreResult<Boolean>> hold = () -> {
                reading.countDown();
                done.await();
                return StoreResult.ok(cap,true,0);
            };
            queue.submit(cap,false,false,hold);
            queue.submit(cap,false,false,hold);
            assertTrue(reading.await(5,TimeUnit.SECONDS));
            Future<?> third = queue.submit(cap,false,false,() -> StoreResult.ok(cap,true,0));
            assertThrows(TimeoutException.class,() -> third.get(50,TimeUnit.MILLISECONDS));
            done.countDown();
            third.get(5,TimeUnit.SECONDS);
        } finally { done.countDown(); }
    }

    @Test public void simultaneousCommandsAndSessionRevocation() throws Exception {
        ScopeAuthority root = new ScopeAuthority();
        ScopeCapability cap = root.issue(ScopeCapability.Kind.EPHEMERAL);
        ExecutorService callers = Executors.newFixedThreadPool(8);
        try (StoreDispatcher queue = new StoreDispatcher();
             ScopedMemoryStore memory = new ScopedMemoryStore(root,cap,queue)) {
            for (PreferenceKey key : new PreferenceKey[]{PreferenceKey.COMICS,PreferenceKey.NOVELS}) {
                java.util.UUID id = java.util.UUID.randomUUID();
                CyclicBarrier barrier = new CyclicBarrier(8);
                Callable<StoreResult<CommandReceipt>> attempt = () -> {
                    barrier.await(5,TimeUnit.SECONDS);
                    return memory.set(key,"reading",id,0).get(5,TimeUnit.SECONDS);
                };
                CommandReceipt committed = null;
                for (Future<StoreResult<CommandReceipt>> job :
                        callers.invokeAll(java.util.Collections.nCopies(8,attempt))) {
                    StoreResult<CommandReceipt> result = job.get();
                    assertEquals(StoreResult.Code.OK,result.code);
                    if (committed==null) committed=result.value;
                    assertSame(committed,result.value);
                }
                assertEquals(1,memory.read(key).get().revision);
                assertEquals(StoreResult.Code.INVALID,memory.set(key,"dropped",id,0).get().code);
            }
            root.revoke(cap);
            assertEquals(StoreResult.Code.DENIED,memory.set(PreferenceKey.MEDIA,"novels",
                java.util.UUID.randomUUID(),0).get().code);
            assertEquals(StoreResult.Code.DENIED,memory.read(PreferenceKey.MEDIA).get().code);
        } finally { callers.shutdownNow(); }
    }
}
