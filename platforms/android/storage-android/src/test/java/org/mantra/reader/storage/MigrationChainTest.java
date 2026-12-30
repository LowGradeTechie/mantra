package org.mantra.reader.storage;

import org.junit.Test;
import static org.junit.Assert.*;

public class MigrationChainTest {
    @Test public void versions() {
        for (boolean ordinary : new boolean[]{false,true}) {
            java.util.List<String> all = MigrationChain.steps(0,3,ordinary);
            assertEquals(ordinary ? 6 : 4,all.size());
            for (int i=1;i<=2;i++) {
                java.util.List<String> split = MigrationChain.steps(0,i,ordinary);
                split.addAll(MigrationChain.steps(i,3,ordinary));
                assertEquals(all,split);
            }
        }
        assertThrows(IllegalArgumentException.class,() -> MigrationChain.steps(4,3,true));
    }
}
