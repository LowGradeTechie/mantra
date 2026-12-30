package org.mantra.domain.identity;
import java.util.UUID;

public final class MediaKeys {
    public enum Medium { COMICS, NOVELS }
    public enum Relation { ADAPTATION, SAME_WORK, SAME_EDITION, SAME_CHAPTER }
    public static final class Adaptation {
        public final Relation kind=Relation.ADAPTATION;
        public final UUID original;
        public final Medium medium;
        public Adaptation(UUID original,Medium medium) {
            this.original=require(original);
            this.medium=java.util.Objects.requireNonNull(medium);
        }
        @Override public String toString() { return tuple(kind.name(),original.toString(),medium.name()); }
    }
    public static UUID id(String wire) {
        UUID id=UUID.fromString(wire);
        if(!wire.equals(id.toString())) throw new IllegalArgumentException("wire");
        return require(id);
    }
    public static UUID require(UUID id) {
        if(id.version()!=4 || id.variant()!=2) throw new IllegalArgumentException("uuid");
        return id;
    }
    public static int compare(UUID x,UUID y) {
        int hi=Long.compare(x.getMostSignificantBits()^Long.MIN_VALUE,y.getMostSignificantBits()^Long.MIN_VALUE);
        return hi!=0 ? hi : Long.compare(x.getLeastSignificantBits()^Long.MIN_VALUE,y.getLeastSignificantBits()^Long.MIN_VALUE);
    }
    public static final class Listing {
        public final String source, scope, item;
        public Listing(String source,String scope,String item) {
            this.source=key(source); this.scope=key(scope); this.item=key(item);
        }
        public String chapter(String stableKey) { return tuple(source,scope,item,key(stableKey)); }
        @Override public String toString() { return tuple(source,scope,item); }
        @Override public boolean equals(Object o) { return o instanceof Listing && o.toString().equals(toString()); }
        @Override public int hashCode() { return toString().hashCode(); }
    }
    static String key(String s) {
        if(s==null || s.isEmpty() || s.indexOf(0)>=0 || !java.nio.charset.StandardCharsets.UTF_8.newEncoder().canEncode(s))
            throw new IllegalArgumentException("key");
        return s;
    }
    public static String tuple(String... parts) {
        StringBuilder b=new StringBuilder();
        for(String part:parts) b.append(part.length()).append(':').append(part);
        return b.toString();
    }
}
