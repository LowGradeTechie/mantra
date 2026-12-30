package org.mantra.domain.data;

import org.junit.Test;
import static org.junit.Assert.*;

public class PreferenceContractTest {
    @Test public void whitelistAndScope() {
        ScopeAuthority root = new ScopeAuthority();
        for (ScopeCapability.Kind kind : ScopeCapability.Kind.values()) {
            ScopeCapability c = root.issue(kind);
            assertFalse(ExportEligibility.preference(root,c,StoreResult.ok(c,"light",1),PreferenceKey.THEME));
            assertFalse(PreferenceKey.HISTORY.accepts("v1:private"));
            assertFalse(PreferenceKey.NAVIGATION.accepts("left"));
            for (PreferenceKey k : PreferenceKey.values()) assertFalse(k.accepts("content://grant"));
            assertEquals(kind == ScopeCapability.Kind.ORDINARY,
                ExportEligibility.preference(root, c, StoreResult.ok(c,"reading",1),PreferenceKey.NOVELS));
            root.revoke(c);
            assertFalse(ExportEligibility.preference(root,c,StoreResult.ok(c,"reading",1),PreferenceKey.COMICS));
        }
        assertFalse(java.util.Arrays.equals(CommandReceipt.digest(PreferenceKey.COMICS,"reading",0),
            CommandReceipt.digest(PreferenceKey.NOVELS,"reading",0)));
    }
}
