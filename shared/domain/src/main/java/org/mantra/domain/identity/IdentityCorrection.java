package org.mantra.domain.identity;
import java.util.*;
import static org.mantra.domain.identity.MediaKeys.*;

public final class IdentityCorrection {
    public enum Action { APPROVE, DENY, UNDO }
    public final UUID id, low, high, writer;
    public final long stamp;
    public final Action action;
    public final Set<UUID> observed;
    public IdentityCorrection(UUID id,UUID a,UUID b,Action action,long stamp,UUID writer,Collection<UUID> seen) {
        this.id=require(id); this.writer=require(writer); this.stamp=stamp;
        if(a.equals(b) || stamp<0 || seen.size()>128 || seen.contains(id)) throw new IllegalArgumentException("vote");
        low=require(compare(a,b)<0?a:b); high=require(a.equals(low)?b:a);
        this.action=Objects.requireNonNull(action);
        TreeSet<UUID> ids=new TreeSet<>(MediaKeys::compare);
        for(UUID v:seen) ids.add(require(v));
        if(action==Action.UNDO && ids.isEmpty()) throw new IllegalArgumentException("undo");
        observed=Collections.unmodifiableSet(ids);
    }
    public String pair() { return low.toString()+high; }
}
