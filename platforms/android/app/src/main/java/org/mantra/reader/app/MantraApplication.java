package org.mantra.reader.app;

import java.util.concurrent.*;
import java.util.*;
import org.mantra.reader.ui.design.DisplayTypography;
import org.mantra.domain.data.*;
import org.mantra.reader.storage.*;

/** Only the Library process requests this lazy composition root. */
public final class MantraApplication extends android.app.Application implements ScopeDirectories.Registry {
    private final ScopeAuthority authority = new ScopeAuthority();
    private final ScopeCapability ordinary = authority.issue(ScopeCapability.Kind.ORDINARY);
    private final StoreDispatcher queue = new StoreDispatcher();
    private volatile AndroidScopedStore store;
    org.mantra.domain.identity.IdentityWriter identity() { return store.identity(); }
    org.mantra.domain.identity.CatalogReader catalog() { return store.catalog(); }

    public boolean registered(ScopeAuthority candidate) { return candidate == authority; }

    Future<StoreResult<Boolean>> open(Runnable ready, Runnable failed) {
        return queue.submit(ordinary,true,false,() -> {
            try {
                if (store == null) store = new AndroidScopedStore(new ScopeDirectories(this,authority,ordinary),queue);
            } catch (Exception error) {
                failed.run();
                throw error;
            }
            ready.run();
            return StoreResult.ok(ordinary,true,0);
        });
    }

    // Never wait for a store future on its own dispatcher or the UI thread.
    private final ExecutorService uiStore = Executors.newSingleThreadExecutor();
    private final EnumMap<PreferenceKey,Long> revisions = new EnumMap<>(PreferenceKey.class);

    void loadShell(java.util.function.Consumer<Map<PreferenceKey,String>> ready,Runnable failure) {
        open(() -> uiStore.execute(() -> {
            Map<PreferenceKey,String> values=new EnumMap<>(PreferenceKey.class);
            try {
                for (PreferenceKey key:PreferenceKey.values()) {
                    StoreResult<String> result=store.preferences().read(key).get(5,TimeUnit.SECONDS);
                    if (!valid(result)) { failure.run(); return; }
                    revisions.put(key,result.revision);
                    if (result.value!=null) values.put(key,result.value);
                }
                ready.accept(values);
            } catch (Exception error) { failure.run(); }
        }),failure);
    }

    private boolean valid(StoreResult<?> result) {
        return result.scope==ordinary && authority.live(ordinary) && result.code==StoreResult.Code.OK;
    }

    void font(Runnable loaded) {
        uiStore.execute(()->{
            DisplayTypography.load(this);
            loaded.run();
        });
    }

    void write(PreferenceKey key,String value,java.util.function.Consumer<Boolean> done) {
        uiStore.execute(()->{
            boolean ok=false;
            try {
                StoreResult<CommandReceipt> result=store.preferences().set(key,value,UUID.randomUUID(),
                        revisions.get(key)).get(5,TimeUnit.SECONDS);
                StoreResult<String> actual=store.preferences().read(key).get(5,TimeUnit.SECONDS);
                if (valid(actual)) {
                    revisions.put(key,actual.revision);
                    ok=valid(result) && value.equals(actual.value);
                }
            } catch (Exception unavailable) { /* Keep last acknowledged state. */ }
            done.accept(ok);
        });
    }
}
