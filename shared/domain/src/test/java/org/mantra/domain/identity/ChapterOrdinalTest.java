package org.mantra.domain.identity;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.mantra.domain.identity.ChapterOrdinal.*;
import static org.mantra.domain.identity.ChapterOrdinal.Convention.*;
public class ChapterOrdinalTest {
    @Test public void numbers() {
        assertEquals(parse("21.1",DECIMAL).millionths,parse("21.10",DECIMAL).millionths);
        assertEquals(10,parse("21.10",DOT_PART).part);
        assertNull(parse("21.10",UNKNOWN).millionths);
        assertEquals(Long.valueOf(-1),parse("-0.000001",DECIMAL).millionths);
        for(String s:new String[]{"1000000","2.0000001","３","1e5","21."}) assertNull(parse(s,DECIMAL).millionths);
    }
}
