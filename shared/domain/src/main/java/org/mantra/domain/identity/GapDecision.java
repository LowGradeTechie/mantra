package org.mantra.domain.identity;
import java.util.*;
import org.mantra.domain.identity.SourceCoverage.Row;

/** Only a current full inventory can prove absence. UI filters never enter this API. */
public final class GapDecision {
    public enum Kind { NORMAL, PROVEN_GAP, INDETERMINATE }
    public enum Response { RETRY, WAIT, EXPLICIT_SKIP, TRY_ALTERNATE }
    public final Kind kind;
    public final Row preferred;
    public final UUID from,to,missing;
    public final List<Row> alternatives;
    private GapDecision(Kind kind,Row preferred,UUID from,UUID to,UUID missing,List<Row> alternatives) {
        this.kind=kind; this.preferred=preferred; this.from=from; this.to=to; this.missing=missing;
        this.alternatives=Collections.unmodifiableList(alternatives);
    }
    public static GapDecision check(UUID from,UUID to,Row preferred,List<Row> compatible,
        List<ChapterSequence> sequence,boolean authoritative,boolean independentlyCorroborated,long now) {
        GapDecision uncertain=new GapDecision(Kind.INDETERMINATE,preferred,from,to,null,Collections.emptyList());
        if(!authoritative && !independentlyCorroborated || !preferred.exact || now>=preferred.source.expires ||
           !preferred.has(to.toString())) return uncertain;
        int start=-1,end=-1;
        Set<UUID> seen=new HashSet<>();
        for(int i=0;i<sequence.size();i++) {
            ChapterSequence c=sequence.get(i);
            if(!seen.add(c.active)) return uncertain;
            if(c.active.equals(from)) start=i;
            if(c.active.equals(to)) end=i;
        }
        if(start<0 || end<=start) return uncertain;
        ChapterSequence base=sequence.get(start);
        for(int i=start;i<=end;i++) {
            ChapterSequence c=sequence.get(i);
            if(!c.main() || !base.volume.equals(c.volume) || !base.sequence.equals(c.sequence) ||
               !base.edition.equals(c.edition) || i>start && sequence.get(i-1).compareTo(c)>=0) return uncertain;
            if(i>start && i<end && preferred.has(c.active.toString())) return uncertain;
        }
        if(end==start+1) return new GapDecision(Kind.NORMAL,preferred,from,to,null,Collections.emptyList());
        UUID next=sequence.get(start+1).active;
        List<Row> choices=new ArrayList<>();
        for(Row r:compatible) if(!r.source.id.equals(preferred.source.id) && now<r.source.expires &&
            r.has(next.toString())) choices.add(r);
        return new GapDecision(Kind.PROVEN_GAP,preferred,from,to,next,choices);
    }
}
