package org.mantra.domain.identity;
import java.util.*;

public final class SourceCoverage {
    public enum State { MATCHED, NO_MATCH, PENDING, UNAVAILABLE, DENIED, OUTSIDE }
    public enum Access { LOCAL, AUTHORIZED, PREVIEW, WITHDRAWN, UNACQUIRED, EXTERNAL, DENIED }
    public enum Star { NONE, PROVISIONAL, DEFINITIVE }
    public static final class Unit {
        public final String canonical;
        public final int part,total;
        public final Access access;
        public final boolean reviewed;
        public Unit(String canonical,int part,int total,Access access,boolean reviewed) {
            this.canonical=MediaKeys.key(canonical); this.part=part; this.total=total;
            this.access=access; this.reviewed=reviewed;
        }
    }
    public static final class Source {
        public final String id,revision;
        public final long grant,observed,expires;
        public final int order;
        public final State state;
        public final Integer upper;
        public final boolean complete;
        public final List<Unit> units;
        public Source(String id,int order,State state,String revision,long grant,long observed,long expires,
                      boolean complete,Integer upper,List<Unit> units) {
            this.id=MediaKeys.key(id); this.order=order; this.state=state; this.revision=revision;
            this.grant=grant; this.observed=observed; this.expires=expires;
            this.complete=complete; this.upper=upper; this.units=Collections.unmodifiableList(new ArrayList<>(units));
        }
    }
    public static final class Row {
        public final Source source;
        public final boolean exact,stale,external;
        public final Integer count,upper;
        private final Set<String> whole=new HashSet<>();
        private Star star=Star.NONE;
        private Integer deficit;
        public Star star() { return star; }
        public Integer deficit() { return deficit; }
        public boolean has(String id) { return !stale && whole.contains(id); }
        Row(Source s,long now) {
            source=s; stale=now<s.observed || now>=s.expires;
            Map<String,Set<Integer>> parts=new HashMap<>();
            Map<String,Integer> totals=new HashMap<>();
            Set<String> ambiguous=new HashSet<>();
            boolean certain=s.complete && !stale, outside=false,eligible=false;
            if(s.state==State.MATCHED) for(Unit u:s.units) {
                if(u.access==Access.EXTERNAL) outside=true;
                if(u.access!=Access.LOCAL && u.access!=Access.AUTHORIZED) continue;
                eligible=true;
                if(!u.reviewed || u.total<1 || u.part<1 || u.part>u.total) { certain=false; continue; }
                Integer total=totals.put(u.canonical,u.total);
                if(total!=null && total!=u.total) ambiguous.add(u.canonical);
                Set<Integer> seen=parts.get(u.canonical);
                if(seen==null) parts.put(u.canonical,seen=new HashSet<>());
                seen.add(u.part);
            }
            for(String key:parts.keySet()) {
                if(ambiguous.contains(key)) certain=false;
                else if(parts.get(key).size()==totals.get(key)) whole.add(key);
            }
            external=outside && !eligible;
            count=s.state==State.MATCHED && !external && (!whole.isEmpty() || certain)?whole.size():null;
            exact=count!=null && certain;
            upper=stale || s.upper==null || s.upper<whole.size()?null:s.upper;
        }
        private boolean competes() {
            return !external && (source.state==State.MATCHED || source.state==State.PENDING || source.state==State.UNAVAILABLE);
        }
    }
    public static List<Row> rank(Collection<Source> census,long now) {
        List<Row> rows=new ArrayList<>();
        Set<String> ids=new HashSet<>();
        for(Source s:census) {
            if(!ids.add(s.id)) throw new IllegalArgumentException("duplicate source");
            rows.add(new Row(s,now));
        }
        Collections.sort(rows,(a,b)->{
            int c=Integer.compare(b.count==null?-1:b.count,a.count==null?-1:a.count);
            if(c==0) c=Boolean.compare(b.exact,a.exact);
            if(c==0) c=Integer.compare(a.source.order,b.source.order);
            return c!=0?c:a.source.id.compareTo(b.source.id);
        });
        if(rows.isEmpty() || rows.get(0).count==null) return rows;
        Row first=rows.get(0);
        boolean definitive=first.exact;
        for(Row r:rows) if(r.competes() && !r.exact && (r.upper==null || r.upper>=first.count)) definitive=false;
        first.star=definitive?Star.DEFINITIVE:Star.PROVISIONAL;
        if(definitive) for(Row r:rows) if(r!=first && r.exact) r.deficit=r.count-first.count;
        return Collections.unmodifiableList(rows);
    }
}

