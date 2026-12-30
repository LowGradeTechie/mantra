package org.mantra.domain.data;

public final class ExportEligibility {
    private ExportEligibility() {}
    public static boolean preference(ScopeAuthority authority, ScopeCapability cap,
                                     StoreResult<String> result, PreferenceKey key) {
        return authority.live(cap) && cap.kind == ScopeCapability.Kind.ORDINARY &&
            result.scope == cap && result.code == StoreResult.Code.OK &&
            key != null && key.portable() && key.accepts(result.value);
    }
}
