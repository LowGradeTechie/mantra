package org.mantra.domain.data;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mantra.domain.data.ScopeCapability.Kind.*;

public class ScopeAuthorityTest {
    @Test public void revokeAndRoute() {
        ScopeAuthority root = new ScopeAuthority();
        ScopeCapability p = root.issue(PRIVATE), o = root.issue(ORDINARY);
        assertFalse(new ScopeAuthority().live(o));
        assertFalse(root.deliver(p, 1, 2, () -> fail()));
        root.revoke(p);
        assertFalse(root.deliver(p, 1, 1, () -> fail()));
        assertTrue(root.live(o));
        assertNotSame(root.issue(PRIVATE), p);
    }
}
