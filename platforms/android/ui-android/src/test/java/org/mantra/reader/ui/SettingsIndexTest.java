package org.mantra.reader.ui;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mantra.reader.ui.settings.SettingsIndex.*;

public class SettingsIndexTest {
    @Test public void localTerms() {
        assertTrue(matches(0,"Apariencia","Pantalla","  pantalla LIGht "));
        assertTrue(matches(1,"Handedness","Navigation","LEFT"));
        assertFalse(matches(3,"Comics","Library","novels"));
        for (int i=0;i<KEYS.length;i++) {
            assertTrue(matches(i,"","", ""));
            for (String value:KEYS[i].choices()) assertTrue(KEYS[i].accepts(value));
        }
    }
}
