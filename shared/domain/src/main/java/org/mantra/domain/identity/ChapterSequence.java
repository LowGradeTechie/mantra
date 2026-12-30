package org.mantra.domain.identity;
import java.util.UUID;

public final class ChapterSequence implements Comparable<ChapterSequence> {
    public enum Lane { START, MAIN, EXTRA, END }
    public final UUID edition,original,active;
    public final String volume,sequence,stableKey,partKey;
    public final int volumeSort,rank;
    public final Lane lane;
    public final ChapterOrdinal ordinal;
    public ChapterSequence(UUID edition,UUID original,UUID active,String stableKey,String sequence,
        String volume,int volumeSort,Lane lane,ChapterOrdinal ordinal,String partKey,int rank) {
        this.edition=MediaKeys.require(edition); this.original=MediaKeys.require(original);
        this.active=MediaKeys.require(active); this.stableKey=MediaKeys.key(stableKey);
        this.sequence=sequence; this.volume=volume; this.volumeSort=volumeSort; this.lane=lane;
        this.ordinal=ordinal; this.partKey=partKey; this.rank=rank;
    }
    public long[] sort() {
        boolean placed=lane==Lane.START || lane==Lane.END;
        boolean unknown=!placed && ordinal.millionths==null;
        long value=lane==Lane.START?Long.MIN_VALUE:lane==Lane.END?Long.MAX_VALUE:
            unknown?(long)rank:ordinal.millionths.longValue();
        return new long[]{volumeSort,unknown?1:0,value,lane.ordinal(),ordinal.part};
    }
    public int compareTo(ChapterSequence b) {
        long[] x=sort(),y=b.sort();
        for(int i=0;i<x.length;i++) if(x[i]!=y[i]) return Long.compare(x[i],y[i]);
        return MediaKeys.compare(original,b.original);
    }
    public boolean main() {
        return lane==Lane.MAIN && ordinal.millionths!=null && !volume.isEmpty() && !sequence.isEmpty();
    }
}
