package org.mantra.reader.storage;

import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import org.mantra.domain.data.*;

public final class StoreDispatcher implements AutoCloseable {
    private final AtomicInteger pending = new AtomicInteger();
    private final AtomicLong sequence = new AtomicLong();
    private final ThreadPoolExecutor writer = pool(1), readers = pool(2);

    private static ThreadPoolExecutor pool(int size) {
        return new ThreadPoolExecutor(size, size, 30, TimeUnit.SECONDS, new PriorityBlockingQueue<>());
    }

    static final class Budget {
        private final long start = System.nanoTime();
        private int rows;
        boolean next() { return rows++ < 200 && System.nanoTime() - start < 25000000L; }
    }

    private class Job<T> extends FutureTask<T> implements Comparable<Job<?>> {
        final boolean background;
        final long order = sequence.getAndIncrement();
        private boolean started;
        Job(boolean background, Callable<T> task) { super(task); this.background = background; }
        @Override public int compareTo(Job<?> other) {
            return background == other.background ? Long.compare(order, other.order) : background ? 1 : -1;
        }
        @Override public synchronized boolean cancel(boolean interrupt) {
            return !started && super.cancel(false);
        }
        @Override public void run() {
            synchronized (this) { started = true; }
            pending.decrementAndGet();
            super.run();
        }
    }

    public <T> Future<StoreResult<T>> submit(ScopeCapability cap, boolean write, boolean background,
                                            Callable<StoreResult<T>> work) {
        return submit(cap,write,background,work,() -> {});
    }

    <T> Future<StoreResult<T>> submit(ScopeCapability cap, boolean write, boolean background,
                                     Callable<StoreResult<T>> work,Runnable cleanup) {
        Job<StoreResult<T>> job = new Job<>(background, () -> {
            try { return work.call(); }
            catch (SecurityException e) { return StoreResult.error(cap, StoreResult.Code.DENIED,"scope",0); }
            catch (Exception e) { return StoreResult.error(cap, StoreResult.Code.NEEDS_ACTION,"storage",0); }
        }) { @Override protected void done() { cleanup.run(); } };
        if (pending.incrementAndGet() <= (background ? 28 : 32)) {
            try { (write ? writer : readers).execute(job); return job; }
            catch (RejectedExecutionException closed) { /* return typed deferral below */ }
        }
        pending.decrementAndGet();
        cleanup.run();
        FutureTask<StoreResult<T>> busy = new FutureTask<>(() ->
            StoreResult.error(cap, StoreResult.Code.RETRYABLE,"busy",0));
        busy.run();
        return busy;
    }
    @Override public void close() { writer.shutdown(); readers.shutdown(); }
}
