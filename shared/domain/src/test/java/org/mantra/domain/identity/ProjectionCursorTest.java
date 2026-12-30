package org.mantra.domain.identity;
import org.junit.Test;
import static org.junit.Assert.*;
public class ProjectionCursorTest {
    @Test public void prefix() {
        byte[] lower={0,127,-1};
        assertArrayEquals(new byte[]{0,-128},ProjectionCursor.successor(lower));
        assertEquals(127,lower[1]);
        assertThrows(IllegalArgumentException.class,()->ProjectionCursor.successor(new byte[0]));
    }
}
