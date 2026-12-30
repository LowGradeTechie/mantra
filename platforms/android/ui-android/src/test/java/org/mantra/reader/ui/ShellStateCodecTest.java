package org.mantra.reader.ui;

import java.util.*;
import org.junit.Test;
import org.mantra.reader.ui.navigation.*;
import static org.junit.Assert.*;
import static org.mantra.domain.data.PreferenceKey.*;

public class ShellStateCodecTest {
    @Test public void restoreOrdinaryOnly() {
        ShellState s=new ShellState(Collections.emptyMap());
        s.media[1].category="completed";
        s.media[0].discovery=new ShellState.Anchor("id_01","004",-51);
        s.child=RouteKey.SEARCH;
        s.searchScope="both";
        String saved=ShellStateCodec.save(s);
        assertFalse(saved.contains("both"));
        ShellState target=new ShellState(Collections.emptyMap());
        for (String bad:new String[]{null,"",saved.replace("ordinary","private"),
                saved.replace("SEARCH","INCOGNITO"),saved.replace("004","!"),saved.replace("comics","novels")}) {
            ShellStateCodec.restore(target,bad);
            assertNull(target.child);
            assertNull(target.media[1].category);
        }
        ShellStateCodec.restore(target,saved);
        assertEquals(RouteKey.SEARCH,target.child);
        assertEquals(-51,target.current().discovery.offset);
        assertEquals("completed",new ShellState(Collections.singletonMap(HISTORY,
                ShellStateCodec.history(target))).media[1].category);
    }
    @Test public void nextThenPreviousThenHeading() {
        ShellState.Anchor a=new ShellState.Anchor("removed","b",1);
        SortedMap<String,String> rows=new TreeMap<>();
        assertEquals("heading",a.resolve(rows));
        rows.put("a","previous");
        assertEquals("previous",a.resolve(rows));
        rows.put("c","next");
        assertEquals("next",a.resolve(rows));
        rows.put("d","removed");
        assertEquals("removed",a.resolve(rows));
    }
}
