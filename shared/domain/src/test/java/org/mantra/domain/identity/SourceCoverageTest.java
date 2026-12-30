package org.mantra.domain.identity;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
import static org.mantra.domain.identity.SourceCoverage.*;
import static org.mantra.domain.identity.IdentityResolverTest.id;
public class SourceCoverageTest {
    static Source source(String key,int n,boolean full,Integer upper,long expires) {
        List<Unit> units=new ArrayList<>();
        for(int i=1;i<=n;i++) units.add(new Unit(id(i).toString(),1,1,Access.LOCAL,true));
        if(n>0) units.add(units.get(0));
        units.add(new Unit("parts",1,2,Access.AUTHORIZED,true));
        units.add(new Unit("preview",1,1,Access.PREVIEW,true));
        return new Source(key,1,State.MATCHED,"r",1,0,expires,full,upper,units);
    }
    @Test public void ranks() {
        Source a=source("a",25,true,null,10),b=source("b",24,true,null,10),c=source("c",23,true,null,10);
        List<Row> rows=rank(Arrays.asList(b,c,a),1);
        assertEquals(Star.DEFINITIVE,rows.get(0).star());
        assertEquals(Integer.valueOf(-1),rows.get(1).deficit());
        assertEquals(Integer.valueOf(-2),rows.get(2).deficit());
        assertEquals(Integer.valueOf(0),rank(Arrays.asList(source("d",25,true,null,10),a),1).get(1).deficit());
        for(int bound:new int[]{24,25}) {
            rows=rank(Arrays.asList(a,b,source("p",22,false,bound,10)),1);
            assertEquals(bound==24?Star.DEFINITIVE:Star.PROVISIONAL,rows.get(0).star());
            assertNull(rows.get(2).deficit());
            if(bound==25) assertNull(rows.get(1).deficit());
        }
        assertEquals(Star.PROVISIONAL,rank(Arrays.asList(a,b),11).get(0).star());
        assertEquals(Star.NONE,rank(Arrays.asList(source("x",0,false,null,10)),1).get(0).star());
    }
    @Test public void partsAccessAndCensus() {
        List<Unit> units=Arrays.asList(new Unit("1",1,2,Access.LOCAL,true),new Unit("1",2,2,Access.AUTHORIZED,true),
            new Unit("1",2,2,Access.LOCAL,true),new Unit("2",1,1,Access.UNACQUIRED,true),
            new Unit("3",1,1,Access.WITHDRAWN,true));
        Source a=new Source("a",0,State.MATCHED,"rev",1,0,10,true,null,units);
        Source b=new Source("b",1,State.DENIED,"rev",2,0,10,true,null,units);
        Source c=new Source("c",2,State.MATCHED,"rev",1,0,10,true,null,
            Collections.singletonList(new Unit("1",1,1,Access.EXTERNAL,true)));
        List<Row> rows=rank(Arrays.asList(a,b,c),1);
        assertEquals(Integer.valueOf(1),rows.get(0).count);
        assertNull(rows.get(1).count);
        assertTrue(rows.get(2).external);
        assertFalse(rank(Collections.singletonList(b),1).get(0).has("1"));
        assertEquals(Integer.valueOf(0),rank(Collections.singletonList(source("zero",0,true,null,10)),1).get(0).count);
        assertEquals(Star.PROVISIONAL,rank(Arrays.asList(a,new Source("p",1,State.PENDING,"r",1,0,10,false,null,
            Collections.emptyList())),1).get(0).star());
    }
}
