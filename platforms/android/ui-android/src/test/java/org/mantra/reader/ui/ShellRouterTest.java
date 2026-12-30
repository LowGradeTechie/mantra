package org.mantra.reader.ui;

import org.junit.Test;
import java.util.Collections;
import org.mantra.reader.ui.navigation.*;
import org.mantra.domain.data.ScopeCapability;
import static org.mantra.domain.data.PreferenceKey.*;
import static org.mantra.reader.ui.navigation.RouteKey.*;
import static org.junit.Assert.*;

public class ShellRouterTest {
    @Test public void committedSwitchAndBack() {
        ShellState s=new ShellState(Collections.singletonMap(NOVELS,"completed"));
        ShellRouter r=new ShellRouter(s);
        assertEquals("comics",s.medium());
        assertEquals("reading",s.category());
        assertFalse(r.ownsBack());
        assertFalse(r.begin(MEDIA,"comics"));
        assertTrue(r.select(false,"on_hold"));
        r.finish(true);
        assertTrue(r.select(true,s.category()));
        r.finish(true);
        assertTrue(s.current().favorites);
        r.open(DISCOVERY);
        s.current().discovery=new ShellState.Anchor("abc","03",18);
        r.open(SEARCH);
        s.searchScope="both";
        assertTrue(r.back());
        assertEquals(DISCOVERY,s.top());
        assertFalse(r.open(DISCOVERY));
        assertTrue(r.begin(MEDIA,"novels"));
        assertFalse(r.begin(MEDIA,"novels"));
        r.finish(false);
        assertEquals(DISCOVERY,s.top());
        assertEquals("comics",s.medium());
        assertTrue(r.begin(MEDIA,"novels"));
        r.finish(true);
        assertEquals(LIBRARY,s.top());
        assertEquals("completed",s.category());
        assertFalse(s.current().favorites);
        r.open(MENU);
        r.begin(MEDIA,"comics");
        r.finish(true);
        assertEquals(LIBRARY,s.top());
        assertTrue(s.current().favorites);
        assertEquals("on_hold",s.category());
        assertEquals("abc",s.current().discovery.key);
        r.open(DISCOVERY);
        r.open(MENU);
        assertTrue(r.back());
        assertTrue(r.back());
        assertFalse(r.back());
    }

    @Test public void unavailableRoutesNeverBind() {
        ShellRouter r=new ShellRouter(new ShellState(Collections.emptyMap()));
        for (RouteKey k:new RouteKey[]{OFFICIAL_SOURCES,LOCAL_FILES,UPDATES,DOWNLOADS,STATISTICS,EXTENSIONS,INCOGNITO})
            assertFalse(r.open(k));
        for (RouteKey k:RouteKey.values())
            assertEquals(RouteRegistry.Capability.DENIED,RouteRegistry.capability(k,ScopeCapability.Kind.PRIVATE));
        assertFalse(r.begin(THEME,"invalid"));
        assertTrue(r.begin(THEME,"dark"));
        r.finish(false);
        assertEquals("system",r.state.values.get(THEME));
    }
}
