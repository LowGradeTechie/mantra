package org.mantra.domain.identity;
import java.util.*;
import org.mantra.domain.data.ScopeCapability;

public final class ProjectionCursor {
    public final ScopeCapability scope;
    public final long revision,row;
    public final UUID anchor;
    public final String fingerprint;
    private final long[] tuple;
    private final byte[] key;
    public ProjectionCursor(ScopeCapability cap,long revision,String fingerprint,byte[] key,long[] tuple,long row,UUID anchor) {
        scope=cap; this.revision=revision; this.fingerprint=fingerprint; this.key=key.clone();
        this.tuple=tuple.clone(); this.row=row; this.anchor=anchor;
    }
    public byte[] key() { return key.clone(); }
    public long[] tuple() { return tuple.clone(); }
    public static byte[] successor(byte[] prefix) {
        for(int i=prefix.length-1;i>=0;i--) if((prefix[i]&255)!=255) {
            byte[] high=Arrays.copyOf(prefix,i+1);
            high[i]++;
            return high;
        }
        throw new IllegalArgumentException("unbounded prefix");
    }
}
