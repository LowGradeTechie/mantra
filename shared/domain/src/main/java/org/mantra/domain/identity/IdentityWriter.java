package org.mantra.domain.identity;
import java.util.*;
import java.util.concurrent.Future;
import org.mantra.domain.data.StoreResult;

public interface IdentityWriter {
    /** Last completed live activation including commit or rollback. Zero if deferred before activation. */
    long lastActivationNanos();
    /** Complete affected listing snapshots. The caller retains this command through retries. */
    Future<StoreResult<Publication>> apply(UUID command,List<IdentityEvidence> assertions,
                                          List<IdentityCorrection> corrections,long expectedGraphRevision);
    final class Publication {
        public final UUID command;
        public final boolean replay,pending;
        public final Map<UUID,UUID> roots;
        public final Map<MediaKeys.Listing,MediaKeys.Adaptation> adaptations;
        public final Map<String,IdentityResolver.Reason> reasons;
        public Publication(UUID command,boolean replay,boolean pending,IdentityResolver.Graph graph) {
            adaptations=Collections.unmodifiableMap(new LinkedHashMap<>(graph.adaptations));
            this.command=command; this.replay=replay; this.pending=pending;
            roots=Collections.unmodifiableMap(new LinkedHashMap<>(graph.roots));
            reasons=Collections.unmodifiableMap(new TreeMap<>(graph.decisions));
        }
    }
}
