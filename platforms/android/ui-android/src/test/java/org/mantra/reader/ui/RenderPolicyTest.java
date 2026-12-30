package org.mantra.reader.ui;

import org.junit.Test;
import org.mantra.reader.ui.settings.RenderPolicy;
import org.mantra.reader.ui.navigation.SafeWindowLayout;
import static org.mantra.reader.ui.settings.RenderPolicy.Tier.*;
import static org.junit.Assert.*;

public class RenderPolicyTest {
    @Test public void reducedOverridesPressureAndRecoveryIsBounded() {
        RenderPolicy p=new RenderPolicy();
        p.configure(true,false);
        assertEquals(CONSTRAINED,p.tier());
        for(int i=0;i<10;i++) p.frame(34,i);
        for(int i=10;i<13;i++) p.frame(35,i);
        assertEquals(PRESSURE,p.tier());
        p.configure(false,true);
        assertEquals(REDUCED,p.tier());
        p.configure(false,false);
        for(int i=0;i<35;i++) p.frame(16,60012+i);
        assertEquals(PRESSURE,p.tier());
        p.frame(16,60050);
        assertEquals(CONSTRAINED,p.tier());
        for(int i=0;i<36;i++) p.frame(16,120050+i);
        assertEquals(BALANCED,p.tier());
    }
    @Test public void panesAndPhysicalHand() {
        assertEquals(12,SafeWindowLayout.margin(320));
        assertEquals(16,SafeWindowLayout.margin(599));
        assertEquals(24,SafeWindowLayout.margin(600));
        assertEquals(32,SafeWindowLayout.margin(840));
        assertFalse(SafeWindowLayout.split(840));
        assertTrue(SafeWindowLayout.split(848));
        assertArrayEquals(new int[]{0,300},SafeWindowLayout.rail(true,820,600));
        assertArrayEquals(new int[]{820,300},SafeWindowLayout.rail(false,820,600));
        assertArrayEquals(new int[]{401,900},SafeWindowLayout.pane(900,380,401));
    }
}
