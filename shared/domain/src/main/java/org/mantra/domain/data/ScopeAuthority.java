package org.mantra.domain.data;

import java.util.EnumMap;
import java.util.concurrent.Callable;

public final class ScopeAuthority {
    private final EnumMap<ScopeCapability.Kind, ScopeCapability> active =
        new EnumMap<>(ScopeCapability.Kind.class);
    private long serial;

    public synchronized ScopeCapability issue(ScopeCapability.Kind kind) {
        if (active.containsKey(kind)) throw new IllegalStateException("Already active");
        ScopeCapability cap = new ScopeCapability(kind, ++serial);
        active.put(kind, cap);
        return cap;
    }

    public synchronized boolean live(ScopeCapability cap) {
        return cap != null && active.get(cap.kind) == cap;
    }

    public synchronized void revoke(ScopeCapability cap) {
        if (live(cap)) active.remove(cap.kind);
    }

    // The writer holds this fence through endTransaction. Never wait on a UI thread.
    public synchronized <T> T fenced(ScopeCapability cap, Callable<T> action) throws Exception {
        if (!live(cap)) throw new SecurityException();
        return action.call();
    }

    public synchronized boolean deliver(ScopeCapability cap, long route, long current, Runnable effect) {
        if (!live(cap) || route != current) return false;
        effect.run();
        return true;
    }
}
