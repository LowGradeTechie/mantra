package org.mantra.reader.app;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProcessRoleTest {
    @Test public void onlyExplicitLauncherCanEnter() {
        assertEquals(ProcessRole.LIBRARY, ProcessRole.enter(MainActivity.class.getName()));
        for (String name : new String[]{null, "", ":codec", ":evaluator", "other.MainActivity"})
            assertEquals(ProcessRole.INERT, ProcessRole.enter(name));
    }
}
