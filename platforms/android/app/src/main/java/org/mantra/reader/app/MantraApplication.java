package org.mantra.reader.app;

import java.util.concurrent.Future;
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
}

