package org.mantra.domain.identity;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
import static org.mantra.domain.identity.IdentityResolver.*;
import static org.mantra.domain.identity.IdentityCorrection.Action.*;
import static org.mantra.domain.identity.MediaKeys.Medium.*;

public class IdentityResolverTest {
    static UUID id(int n) { return new UUID(0x4000L,Long.MIN_VALUE+n); }
    static IdentityEvidence fact(int n,String publication,String primary) {
        return new IdentityEvidence(id(n+100),id(n),COMICS,new MediaKeys.Listing("s"+n,"a","item"),
            "Dungeon Reset","press","o"+n,"r1",IdentityEvidence.Rights.PUBLIC,0,100,1,
            primary,"author","en","original","strip","series",publication,"",
            Collections.emptyList(),Collections.emptyList());
    }
    @Test public void confidence() {
        IdentityEvidence a=fact(1,"x",""),b=fact(2,"x",""),c=fact(3,"","");
        assertEquals(80,score(a,c,1).score);
        assertEquals(Reason.REVIEW,choose(a,Arrays.asList(c),1,false).reason);
        assertEquals(95,choose(a,Arrays.asList(c,b),1,false).score);
        assertEquals(Reason.ACCEPTED,choose(a,Arrays.asList(c,b),1,false).reason);
        assertEquals(Reason.HARD_CONFLICT,score(a,b,100).reason);
        List<IdentityEvidence> many=new ArrayList<>();
        for(int i=2;i<=26;i++) many.add(fact(i,"x",i==2?"q":""));
        assertEquals(Reason.TRUNCATED,choose(a,many,1,false).reason);
        assertEquals(Reason.ACCEPTED,choose(fact(1,"","q"),many,1,true).reason);
        assertEquals(3,new HashSet<>(resolve(Arrays.asList(a,b,fact(3,"x","")),Collections.emptyList(),1).roots.values()).size());
        assertTrue(MediaKeys.compare(id(1),new UUID(Long.MIN_VALUE+0x4000,Long.MIN_VALUE))<0);
        assertThrows(IllegalArgumentException.class,()->MediaKeys.id("1-2-4000-8000-1"));
    }
    static IdentityCorrection vote(int n,int x,int y,IdentityCorrection.Action action,UUID... observed) {
        return new IdentityCorrection(id(n),id(x),id(y),action,n,id(90),Arrays.asList(observed));
    }
    @Test public void sharedAuthorityRespectsNegativeAcrossNonRootMembers() {
        List<IdentityEvidence> facts=Arrays.asList(fact(3,"","edition"),fact(2,"","edition"),fact(1,"","edition"));
        Graph g=resolve(facts,Collections.emptyList(),1);
        assertEquals(Collections.singleton(id(1)),new HashSet<>(g.roots.values()));
        Graph split=resolve(facts,Collections.singletonList(vote(12,2,3,DENY)),1);
        assertEquals(id(1),split.roots.get(id(2)));
        assertEquals(id(3),split.roots.get(id(3)));
        assertEquals(Reason.DENIED,split.decisions.get(pair(id(2),id(3))));
    }
    @Test public void separateListingsAndIncompatibleEditionsKeepOriginalOwners() {
        IdentityEvidence a=fact(1,"x","press-id");
        IdentityEvidence b=new IdentityEvidence(a.work,a.edition,a.medium,
            new MediaKeys.Listing("second","a","other"),a.title.original,a.issuer,"origin2",a.revision,
            a.rights,0,100,1,a.primary,a.creator,a.language,a.translation,a.form,a.sequence,
            a.publication,a.anchors,Collections.emptyList(),Collections.emptyList());
        IdentityEvidence c=new IdentityEvidence(a.work,id(3),a.medium,
            new MediaKeys.Listing("third","a","other"),a.title.original,a.issuer,"origin3",a.revision,
            a.rights,0,100,1,"different",a.creator,"fr","translation",a.form,a.sequence,
            a.publication,a.anchors,Collections.emptyList(),Collections.emptyList());
        Graph g=resolve(Arrays.asList(a,b,c),Collections.emptyList(),1);
        assertEquals(2,g.roots.size());
        assertEquals(id(3),g.roots.get(id(3)));
        assertEquals(g.roots,resolve(Arrays.asList(c,b,a),Collections.emptyList(),1).roots);
        assertThrows(IllegalArgumentException.class,()->resolve(Arrays.asList(a,a),Collections.emptyList(),1));
    }
    @Test public void replay() {
        List<IdentityEvidence> nodes=Arrays.asList(fact(1,"",""),fact(2,"",""),fact(3,"",""));
        List<IdentityCorrection> votes=Arrays.asList(vote(10,1,2,APPROVE),vote(11,2,3,APPROVE),vote(12,1,3,DENY));
        for(int i=0;i<6;i++) {
            Collections.swap(votes,i%2,i%2+1);
            Collections.rotate(nodes,1);
            Graph g=resolve(nodes,votes,1);
            assertEquals(id(1),g.roots.get(id(2)));
            assertEquals(id(3),g.roots.get(id(3)));
        }
        List<IdentityCorrection> pair=new ArrayList<>(Arrays.asList(vote(10,1,2,APPROVE),vote(11,1,2,DENY)));
        assertTrue(resolve(nodes,pair,1).decisions.containsValue(Reason.PENDING));
        pair.add(vote(12,1,2,APPROVE,id(10),id(11)));
        assertEquals(id(1),resolve(nodes,pair,1).roots.get(id(2)));
        pair.add(vote(13,1,2,UNDO,id(12)));
        assertEquals(id(2),resolve(nodes,pair,1).roots.get(id(2)));
    }
    @Test public void mixedMediaAndReplayStress() {
        IdentityEvidence a=fact(1,"x","publication");
        for(String conflict:Arrays.asList("media","translation","form","sequence","issuer","scope","mirror")) {
            IdentityEvidence b=new IdentityEvidence(id(102),id(2),conflict.equals("media")?NOVELS:COMICS,
                new MediaKeys.Listing("other","b","item"),"Dungeon Reset","press",conflict.equals("mirror")?"o1":"o2","r",
                conflict.equals("scope")?IdentityEvidence.Rights.SCOPED:IdentityEvidence.Rights.PUBLIC,0,100,1,
                conflict.equals("issuer")?"another":"","author","en",conflict.equals("translation")?"other":"original",
                conflict.equals("form")?"collected":"strip",conflict.equals("sequence")?"reset":"series","x","",
                Collections.emptyList(),Collections.emptyList());
            assertEquals(conflict,id(2),resolve(Arrays.asList(a,b),Collections.emptyList(),1).roots.get(id(2)));
        }
        List<IdentityEvidence> many=new ArrayList<>();
        for(int i=1;i<=64;i++) many.add(fact(i,"x",""));
        Map<UUID,UUID> baseline=resolve(many,Collections.emptyList(),1).roots;
        assertEquals(64,new HashSet<>(baseline.values()).size());
        Random random=new Random(31703);
        for(int i=0;i<30;i++) {
            Collections.shuffle(many,random);
            assertEquals(baseline,resolve(many,Collections.emptyList(),1).roots);
        }
    }
    @Test public void nineControlledWorksAndAdaptation() {
        String[] forms={"manga","manhwa","manhua","comic","webtoon","novel","web novel","book","ebook"};
        String[] names={"Paper Moon","Sea of Ink","Salt Lantern","Copper Town","Glass Orchard",
                        "Glass Orchard","Red Almanac","East of Rain","Six Rivers"};
        List<IdentityEvidence> fixtures=new ArrayList<>();
        Map<String,List<String>> bodies=new HashMap<>();
        Map<UUID,String> positions=new HashMap<>();
        for(int i=0;i<forms.length;i++) {
            MediaKeys.Medium medium=i<5?COMICS:NOVELS;
            String source="archive-"+forms[i];
            // Two synthetic panels or two paragraphs. The second is the expected resume anchor.
            String first=medium==COMICS?"panel:harbor":"The harbor emptied at dawn.";
            String second=medium==COMICS?"panel:lantern":"Only a lantern remained.";
            String locator=medium==COMICS?"page=2,y=0":"paragraph=2,offset=0";
            UUID edition=id(300+i),chapter=id(500+i);
            ChapterSequence entry=new ChapterSequence(edition,chapter,chapter,"unit-1","serial","v1",1,
                ChapterSequence.Lane.MAIN,ChapterOrdinal.parse("1",ChapterOrdinal.Convention.DECIMAL),"",1);
            IdentityEvidence f=new IdentityEvidence(id(200+i),edition,medium,
                new MediaKeys.Listing(source,"offline","work-"+i),names[i],"archive",source,"1",
                IdentityEvidence.Rights.PUBLIC,0,100,1,"","test author","en","original",forms[i],"serial",
                "archive-work-"+i,"",Collections.emptyList(),Collections.singletonList(entry),
                i==4?new MediaKeys.Adaptation(id(205),NOVELS):null);
            fixtures.add(f);
            assertEquals(edition,f.chapters.get(0).edition);
            assertEquals(chapter,f.chapters.get(0).original);
            assertEquals(forms[i],f.form);
            assertEquals(medium,f.medium);
            bodies.put(f.listing.chapter(entry.stableKey),Arrays.asList(names[i]+" "+first,names[i]+" "+second));
            positions.put(chapter,locator);
            assertEquals(edition,resolve(Collections.singletonList(f),Collections.emptyList(),1).roots.get(edition));
        }
        assertEquals(9,new HashSet<>(resolve(fixtures,Collections.emptyList(),1).roots.values()).size());
        assertEquals(Reason.HARD_CONFLICT,score(fixtures.get(4),fixtures.get(5),1).reason);
        Graph graph=resolve(fixtures,Collections.emptyList(),1);
        assertEquals(fixtures.get(5).work,graph.adaptations.get(fixtures.get(4).listing).original);
        assertEquals(MediaKeys.Relation.ADAPTATION,graph.adaptations.get(fixtures.get(4).listing).kind);
        for(IdentityEvidence f:fixtures) {
            ChapterSequence entry=f.chapters.get(0);
            assertEquals(f.medium==COMICS?"page=2,y=0":"paragraph=2,offset=0",positions.get(entry.original));
            assertEquals(f.title.original+(f.medium==COMICS?" panel:lantern":" Only a lantern remained."),
                bodies.get(f.listing.chapter(entry.stableKey)).get(1));
        }
    }
}

