package org.mantra.domain.identity;
import java.util.*;
import static org.mantra.domain.identity.MediaKeys.*;

/** One reviewed listing snapshot. Empty descriptors are unknown, never wild-card evidence. */
public final class IdentityEvidence {
    public enum Rights { PUBLIC, SCOPED, NO_MAPPING, WITHDRAWN }
    public final UUID work, edition;
    public final Medium medium;
    public final Listing listing;
    public final Adaptation adaptation;
    public final TitleKeys title;
    public final String issuer, origin, revision, primary, creator, language, translation, form, sequence,
        publication, anchors;
    public final Rights rights;
    public final long observed, expiry, grant;
    public final List<String> verifiedAliases;
    public final List<ChapterSequence> chapters;

    public IdentityEvidence(UUID work,UUID edition,Medium medium,Listing listing,String title,
        String issuer,String origin,String revision,Rights rights,long observed,long expiry,long grant,
        String primary,String creator,String language,String translation,String form,String sequence,
        String publication,String anchors,List<String> aliases,List<ChapterSequence> chapters) {
        this(work,edition,medium,listing,title,issuer,origin,revision,rights,observed,expiry,grant,
            primary,creator,language,translation,form,sequence,publication,anchors,aliases,chapters,null);
    }
    public IdentityEvidence(UUID work,UUID edition,Medium medium,Listing listing,String title,
        String issuer,String origin,String revision,Rights rights,long observed,long expiry,long grant,
        String primary,String creator,String language,String translation,String form,String sequence,
        String publication,String anchors,List<String> aliases,List<ChapterSequence> chapters,Adaptation adaptation) {
        if(adaptation!=null && (adaptation.medium==medium || adaptation.original.equals(work)))
            throw new IllegalArgumentException("adaptation");
        this.adaptation=adaptation;
        this.work=require(work); this.edition=require(edition); this.medium=Objects.requireNonNull(medium);
        this.listing=Objects.requireNonNull(listing); this.title=new TitleKeys(title);
        this.issuer=key(issuer); this.origin=key(origin); this.revision=key(revision);
        this.rights=Objects.requireNonNull(rights); this.observed=observed; this.expiry=expiry; this.grant=grant;
        this.primary=primary; this.creator=creator.isEmpty()?"":new TitleKeys(creator).strict;
        this.language=language.equals("und")?"":language; this.translation=translation;
        this.form=form; this.sequence=sequence; this.publication=publication; this.anchors=anchors;
        for(String alias:aliases) new TitleKeys(alias);
        verifiedAliases=Collections.unmodifiableList(new ArrayList<>(aliases));
        this.chapters=Collections.unmodifiableList(new ArrayList<>(chapters));
        for(ChapterSequence c:chapters) if(!edition.equals(c.edition)) throw new IllegalArgumentException("subject");
    }
    public boolean live(long now) { return rights!=Rights.WITHDRAWN && observed<=now && now<expiry; }
    public boolean compatible(IdentityEvidence b,long now) {
        return medium==b.medium && live(now) && b.live(now) && rights!=Rights.NO_MAPPING && b.rights!=Rights.NO_MAPPING
            && (rights==Rights.PUBLIC && b.rights==Rights.PUBLIC || listing.scope.equals(b.listing.scope))
            && !different(language,b.language) && !different(translation,b.translation)
            && !different(form,b.form) && !different(sequence,b.sequence)
            && !(issuer.equals(b.issuer) && different(primary,b.primary));
    }
    private static boolean different(String a,String b) { return !a.isEmpty() && !b.isEmpty() && !a.equals(b); }
    public String signature() { return tuple(language,translation,form,sequence); }
    boolean known() { return !language.isEmpty() && !translation.isEmpty() && !form.isEmpty() && !sequence.isEmpty(); }
    Set<String> titles() {
        Set<String> names=new HashSet<>();
        names.add(title.strict);
        for(String s:verifiedAliases) names.add(new TitleKeys(s).strict);
        return names;
    }
}
