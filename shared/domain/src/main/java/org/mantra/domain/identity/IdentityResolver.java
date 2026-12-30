package org.mantra.domain.identity;
import java.util.*;
import static org.mantra.domain.identity.IdentityCorrection.Action.*;

public final class IdentityResolver {
    public enum Reason { ACCEPTED, HARD_CONFLICT, REVIEW, SEPARATE, TRUNCATED, DENIED, PENDING, UNSUPPORTED_JOIN }
    public static final class Match {
        public final UUID edition;
        public final int score;
        public final boolean primary, qualified;
        public final Reason reason;
        Match(UUID id,int points,boolean direct,boolean eligible,Reason reason) {
            edition=id; score=points; primary=direct; qualified=eligible; this.reason=reason;
        }
    }
    private static boolean same(String a,String b) { return !a.isEmpty() && a.equals(b); }
    private static boolean direct(IdentityEvidence a, IdentityEvidence b) {
        return a.issuer.equals(b.issuer) && same(a.primary,b.primary);
    }
    public static Match score(IdentityEvidence a,IdentityEvidence b,long now) {
        if(!a.compatible(b,now)) return new Match(b.edition,0,false,false,Reason.HARD_CONFLICT);
        boolean title=!Collections.disjoint(a.titles(),b.titles()), creator=same(a.creator,b.creator);
        boolean signature=a.known() && a.signature().equals(b.signature());
        boolean independent=!a.origin.equals(b.origin);
        int points=(title?35:0)+(creator?25:0)+(signature?20:0)
            +(independent && same(a.publication,b.publication)?15:0)
            +(independent && same(a.anchors,b.anchors)?15:0);
        boolean primary=direct(a,b) && (!a.issuer.equalsIgnoreCase("ISBN") || signature);
        return new Match(b.edition,points,primary,title && creator && signature && points>=90,
            points>=55?Reason.REVIEW:Reason.SEPARATE);
    }
    /** Caller supplies identifier, exact, then candidate-only buckets in that order. */
    public static Match choose(IdentityEvidence a,Iterable<IdentityEvidence> bucket,long now,boolean uniquePrimary) {
        Map<UUID,Match> best=new LinkedHashMap<>();
        boolean truncated=false;
        for(IdentityEvidence b:bucket) {
            if(a.edition.equals(b.edition)) continue;
            Match prior=best.get(b.edition);
            if(prior==null && best.size()==24) { truncated=true; break; }
            Match m=score(a,b,now);
            if(prior==null || m.primary && !prior.primary || m.primary==prior.primary && m.score>prior.score)
                best.put(b.edition,m);
        }
        Match top=null;
        int second=0,primaries=0;
        for(Match m:best.values()) {
            if(m.reason==Reason.HARD_CONFLICT) continue;
            if(m.primary) primaries++;
            if(top==null || m.primary && !top.primary || m.primary==top.primary && m.score>top.score) {
                if(top!=null) second=Math.max(second,top.score);
                top=m;
            } else second=Math.max(second,m.score);
        }
        if(top==null) return new Match(null,0,false,false,truncated?Reason.TRUNCATED:Reason.SEPARATE);
        Reason r=top.primary && uniquePrimary && primaries==1 ? Reason.ACCEPTED :
            truncated ? Reason.TRUNCATED : primaries>0 ? Reason.REVIEW :
            top.qualified && top.score-second>=15 ? Reason.ACCEPTED : top.reason;
        return new Match(top.edition,top.score,top.primary,top.qualified,r);
    }
    public static final class Graph {
        public final Map<UUID,UUID> roots=new TreeMap<>(MediaKeys::compare);
        public final Map<MediaKeys.Listing,MediaKeys.Adaptation> adaptations=new LinkedHashMap<>();
        public final Map<String,Reason> decisions=new TreeMap<>();
    }
    static String pair(UUID a,UUID b) { return MediaKeys.compare(a,b)<0?a.toString()+b:b.toString()+a; }
    private static Map<String,Reason> votes(Collection<IdentityCorrection> corrections) {
        Map<UUID,IdentityCorrection> byId=new HashMap<>();
        Set<UUID> replaced=new HashSet<>();
        for(IdentityCorrection c:corrections) {
            if(byId.put(c.id,c)!=null) throw new IllegalArgumentException("duplicate vote");
        }
        for(IdentityCorrection c:corrections) for(UUID id:c.observed) {
            IdentityCorrection old=byId.get(id);
            if(old==null || !old.pair().equals(c.pair()) || old.stamp>=c.stamp)
                throw new IllegalArgumentException("causal history");
            replaced.add(id);
        }
        Map<String,Reason> result=new TreeMap<>();
        for(IdentityCorrection c:corrections) if(!replaced.contains(c.id)) {
            Reason next=c.action==APPROVE?Reason.ACCEPTED:c.action==DENY?Reason.DENIED:Reason.SEPARATE;
            Reason prev=result.get(c.pair());
            result.put(c.pair(),prev!=null && prev!=next?Reason.PENDING:next);
        }
        return result;
    }
    private static void index(Map<String,List<IdentityEvidence>> buckets,String key,IdentityEvidence fact) {
        List<IdentityEvidence> bucket=buckets.get(key);
        if(bucket==null) buckets.put(key,bucket=new ArrayList<>());
        bucket.add(fact);
    }
    /** Replay one closed affected set. Positive edges never imply transitive proof. */
    public static Graph resolve(Collection<IdentityEvidence> facts,Collection<IdentityCorrection> history,long now) {
        Graph g=new Graph();
        Map<UUID,IdentityEvidence> nodes=new TreeMap<>(MediaKeys::compare);
        Map<String,Reason> user=votes(history);
        Set<String> proposed=new HashSet<>();
        Map<String,Integer> edges=new TreeMap<>();
        Set<MediaKeys.Listing> listings=new HashSet<>();
        Set<UUID> multiple=new HashSet<>();
        for(IdentityEvidence a:facts) {
            if(!listings.add(a.listing)) throw new IllegalArgumentException("duplicate listing");
            if(a.adaptation!=null && a.live(now) && a.rights==IdentityEvidence.Rights.PUBLIC)
                g.adaptations.put(a.listing,a.adaptation);
            IdentityEvidence prior=nodes.get(a.edition);
            if(prior!=null) {
                if(!prior.work.equals(a.work) || prior.medium!=a.medium || !prior.signature().equals(a.signature()) ||
                    !prior.compatible(a,now)) throw new IllegalArgumentException("inconsistent edition");
                // A second listing is not a second vote. Avoid inferring a new link
                // from only one of several snapshots of the same original.
                multiple.add(a.edition);
                if(prior.listing.toString().compareTo(a.listing.toString())<=0) continue;
            }
            nodes.put(a.edition,a);
            g.roots.put(a.edition,a.edition);
        }
        Map<String,List<IdentityEvidence>> buckets=new HashMap<>();
        for(IdentityEvidence a:nodes.values()) {
            if(multiple.contains(a.edition)) continue;
            if(!a.primary.isEmpty()) index(buckets,MediaKeys.tuple("primary",a.issuer,a.primary),a);
            index(buckets,"strict:"+a.title.strict,a);
            for(String t:a.titles()) index(buckets,"alias:"+t,a);
            index(buckets,"token:"+a.title.latinCandidate,a);
        }
        for(Map.Entry<String,Reason> vote:user.entrySet()) {
            String key=vote.getKey();
            IdentityEvidence a=nodes.get(MediaKeys.id(key.substring(0,36)));
            IdentityEvidence b=nodes.get(MediaKeys.id(key.substring(36)));
            if(a==null || b==null) throw new IllegalArgumentException("unknown subject");
            if(!a.compatible(b,now)) g.decisions.put(key,Reason.HARD_CONFLICT);
            else if(vote.getValue()==Reason.ACCEPTED) edges.put(key,300);
            else if(vote.getValue()!=Reason.SEPARATE) g.decisions.put(key,vote.getValue());
        }
        // Several independent listings may all describe the same issuer edition.
        // Admit the star only when the entire bounded bucket agrees. The normal
        // component checks below still apply to every explicit negative.
        for(IdentityEvidence a:nodes.values()) {
            if(multiple.contains(a.edition) || a.primary.isEmpty() || !a.known()) continue;
            List<IdentityEvidence> group=buckets.get(MediaKeys.tuple("primary",a.issuer,a.primary));
            if(group.get(0)!=a || group.size()<3 || group.size()>25) continue;
            boolean unique=true;
            for(IdentityEvidence b:group) {
                if(!a.signature().equals(b.signature()) || !a.compatible(b,now)) unique=false;
                for(IdentityEvidence c:group) if(!b.compatible(c,now)) unique=false;
            }
            if(unique) for(IdentityEvidence b:group) if(a!=b) {
                String key=pair(a.edition,b.edition);
                if(!edges.containsKey(key) && !g.decisions.containsKey(key)) edges.put(key,200);
            }
        }
        for(IdentityEvidence a:nodes.values()) {
            if(multiple.contains(a.edition)) continue;
            LinkedHashSet<IdentityEvidence> candidates=new LinkedHashSet<>();
            List<String> keys=new ArrayList<>();
            if(!a.primary.isEmpty()) keys.add(MediaKeys.tuple("primary",a.issuer,a.primary));
            keys.add("strict:"+a.title.strict);
            for(String t:a.titles()) keys.add("alias:"+t);
            keys.add("token:"+a.title.latinCandidate);
            int primaries=0;
            outer: for(String lookup:keys) for(IdentityEvidence b:buckets.get(lookup)) {
                if(a==b || a.medium!=b.medium || candidates.contains(b)) continue;
                String key=pair(a.edition,b.edition);
                if(g.decisions.containsKey(key) && (user.get(key)==Reason.DENIED || user.get(key)==Reason.PENDING)) continue;
                if(!a.compatible(b,now)) { g.decisions.put(key,Reason.HARD_CONFLICT); continue; }
                if(direct(a,b)) primaries++;
                candidates.add(b);
                if(candidates.size()>24) break outer;
            }
            Match winner=choose(a,candidates,now,primaries==1);
            if(winner.edition!=null) {
                String key=pair(a.edition,winner.edition);
                if(edges.containsKey(key)) continue;
                if(winner.reason==Reason.ACCEPTED && !proposed.add(key))
                    edges.put(key,winner.primary?200:winner.score);
                else g.decisions.put(key,winner.reason==Reason.ACCEPTED?Reason.REVIEW:winner.reason);
            }
        }
        ArrayList<String> ordered=new ArrayList<>(edges.keySet());
        Collections.sort(ordered,(x,y)->{
            int c=Integer.compare(edges.get(y),edges.get(x));
            return c!=0?c:x.compareTo(y);
        });
        for(String key:ordered) {
            UUID left=g.roots.get(MediaKeys.id(key.substring(0,36))),right=g.roots.get(MediaKeys.id(key.substring(36)));
            UUID root=MediaKeys.compare(left,right)<0?left:right;
            boolean valid=true;
            List<UUID> members=new ArrayList<>();
            for(Map.Entry<UUID,UUID> entry:g.roots.entrySet())
                if(entry.getValue().equals(left)||entry.getValue().equals(right)) members.add(entry.getKey());
            for(UUID x:members) {
                if(!x.equals(root) && !edges.containsKey(pair(root,x))) valid=false;
                for(UUID y:members) if(MediaKeys.compare(x,y)<0) {
                    Reason r=g.decisions.get(pair(x,y));
                    if(!nodes.get(x).compatible(nodes.get(y),now) || r==Reason.DENIED || r==Reason.PENDING || r==Reason.HARD_CONFLICT) valid=false;
                }
            }
            if(valid) for(UUID id:members) g.roots.put(id,root);
            g.decisions.put(key,valid?Reason.ACCEPTED:Reason.UNSUPPORTED_JOIN);
        }
        return g;
    }
}


