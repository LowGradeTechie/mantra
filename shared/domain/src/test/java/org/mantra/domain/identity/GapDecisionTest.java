package org.mantra.domain.identity;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
import static org.mantra.domain.identity.SourceCoverage.*;
import static org.mantra.domain.identity.IdentityResolverTest.id;
public class GapDecisionTest {
    @Test public void boundary() {
        List<ChapterSequence> sequence=new ArrayList<>();
        for(int i=20;i<=24;i++) sequence.add(new ChapterSequence(id(50),id(i),id(i),"k"+i,"main","v",1,
            ChapterSequence.Lane.MAIN,ChapterOrdinal.parse(""+i,ChapterOrdinal.Convention.DECIMAL),"",i));
        Source preferred=new Source("p",0,State.MATCHED,"r",1,0,10,true,null,Arrays.asList(
            new Unit(id(20).toString(),1,1,Access.LOCAL,true),new Unit(id(24).toString(),1,1,Access.LOCAL,true)));
        List<Row> rows=rank(Arrays.asList(preferred,SourceCoverageTest.source("a",24,true,null,10)),1);
        for(int i=20;i<24;i++) {
            GapDecision d=GapDecision.check(id(i),id(24),rows.get(1),rows,sequence,true,false,1);
            assertEquals(i<23?GapDecision.Kind.PROVEN_GAP:GapDecision.Kind.NORMAL,d.kind);
            if(i<23) { assertEquals(id(i+1),d.missing); assertEquals(1,d.alternatives.size()); }
        }
        assertEquals(GapDecision.Kind.INDETERMINATE,GapDecision.check(id(20),id(24),rows.get(1),rows,sequence,false,false,1).kind);
    }
    @Test public void uncertainBoundariesAndDeclinedAlternates() {
        for(MediaKeys.Medium medium:MediaKeys.Medium.values()) {
            String key=medium.name();
            List<ChapterSequence> seq=new ArrayList<>();
            for(int i=20;i<=24;i++) seq.add(new ChapterSequence(id(50),id(i),id(i),"k"+i,key,"v",1,
                ChapterSequence.Lane.MAIN,ChapterOrdinal.parse(""+i,ChapterOrdinal.Convention.DECIMAL),"",i));
            List<Unit> pair=Arrays.asList(new Unit(id(20).toString(),1,1,Access.LOCAL,true),
                new Unit(id(24).toString(),1,1,Access.LOCAL,true));
            Source preferred=new Source("preferred",1,State.MATCHED,"v1",1,0,10,true,null,pair);
            Source alternate=SourceCoverageTest.source("alt",24,true,null,10);
            List<Row> rows=rank(Arrays.asList(preferred,alternate),1);
            Row saved=rows.get(1);
            UUID position=seq.get(0).active;
            GapDecision gap=GapDecision.check(position,id(24),saved,rows,seq,true,false,1);
            assertEquals(id(21),gap.missing);
            assertEquals("alt",gap.alternatives.get(0).source.id);
            // A rejected alternative cannot supply proof or rewrite the durable selection.
            Source denied=new Source("alt",0,State.DENIED,"v2",2,0,10,true,null,alternate.units);
            List<Row> failed=rank(Arrays.asList(denied,preferred),1);
            GapDecision retry=GapDecision.check(gap.from,gap.to,failed.get(0),failed,seq,true,false,2);
            assertEquals(id(21),retry.missing);
            assertTrue(retry.alternatives.isEmpty());
            assertSame(preferred,retry.preferred.source);
            assertEquals(position,retry.from);
            assertEquals(GapDecision.Kind.INDETERMINATE,GapDecision.check(position,id(24),saved,rows,seq,true,false,10).kind);
            // An unfiltered inventory still contains a chapter hidden by a read filter.
            assertEquals(GapDecision.Kind.INDETERMINATE,GapDecision.check(position,id(24),rows.get(0),rows,seq,true,false,1).kind);
            for(String variant:Arrays.asList("special","reset","unknown","edition","alias")) {
                List<ChapterSequence> unstable=new ArrayList<>(seq);
                unstable.set(1,new ChapterSequence(id(variant.equals("edition")?51:50),id(21),id(variant.equals("alias")?20:21),
                    "k21",key,variant.equals("reset")?"v2":"v",1,
                    variant.equals("special")?ChapterSequence.Lane.EXTRA:ChapterSequence.Lane.MAIN,
                    ChapterOrdinal.parse(variant.equals("unknown")?"part":"21",ChapterOrdinal.Convention.DECIMAL),"",21));
                assertEquals(variant,GapDecision.Kind.INDETERMINATE,
                    GapDecision.check(position,id(24),saved,rows,unstable,true,false,1).kind);
            }
            assertEquals(GapDecision.Kind.NORMAL,GapDecision.check(position,id(24),saved,rows,
                Arrays.asList(seq.get(0),seq.get(4)),true,false,1).kind);
        }
    }
}
