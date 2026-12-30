package org.mantra.domain.data;

public interface ScopedStore {
    ScopeCapability scope();
    PreferenceStore preferences();
}
