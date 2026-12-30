package org.mantra.reader.ui.navigation;

import org.mantra.domain.data.ScopeCapability;

public final class RouteRegistry {
    public enum Capability { READY, PROVIDER, TRANSFERS, HISTORY, FILE_ACCESS, PRIVATE_SCOPE, DENIED }

    public static Capability capability(RouteKey key, ScopeCapability.Kind kind) {
        if (key == null || kind != ScopeCapability.Kind.ORDINARY) return Capability.DENIED;
        switch (key) {
            case OFFICIAL_SOURCES: case EXTENSIONS: return Capability.PROVIDER;
            case UPDATES: case DOWNLOADS: return Capability.TRANSFERS;
            case STATISTICS: return Capability.HISTORY;
            case LOCAL_FILES: return Capability.FILE_ACCESS;
            case INCOGNITO: return Capability.PRIVATE_SCOPE;
            default: return Capability.READY;
        }
    }
}
