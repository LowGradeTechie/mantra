package org.mantra.reader.storage;
import android.database.*;
import android.database.sqlite.*;
import java.nio.ByteBuffer;
import java.util.*;
import org.mantra.domain.identity.*;
import static org.mantra.reader.storage.ReceiptTable.bytes;

final class IdentitySql {
    static Cursor query(SQLiteDatabase db,String sql,Object... values) {
        return db.rawQueryWithFactory((database,driver,table,q)->{
            for(int i=0;i<values.length;i++) DatabaseUtils.bindObjectToProgram(q,i+1,values[i]);
            return new SQLiteCursor(driver,table,q);
        },sql,null,null);
    }
    static UUID uuid(byte[] b) {
        ByteBuffer buf=ByteBuffer.wrap(b);
        return new UUID(buf.getLong(),buf.getLong());
    }
    static long number(SQLiteDatabase db,String sql,Object... args) {
        try(Cursor c=query(db,sql,args)) { return c.moveToFirst()?c.getLong(0):0; }
    }
    static long find(SQLiteDatabase db,String table,UUID id) {
        return number(db,"SELECT "+table+"_i FROM "+table+" WHERE uuid=?",bytes(id));
    }
    static long revision(SQLiteDatabase db) {
        return number(db,"SELECT value FROM db_meta WHERE key='identity.revision'");
    }
    static void meta(SQLiteDatabase db,String key,Object value) {
        db.execSQL("INSERT OR REPLACE INTO db_meta VALUES(?,?)",new Object[]{"identity."+key,value});
    }
    static boolean pending(SQLiteDatabase db) {
        return number(db,"SELECT 1 FROM db_meta WHERE key='identity.pending'")!=0;
    }
    private static byte[] utf(String s) { return s.getBytes(java.nio.charset.StandardCharsets.UTF_8); }
    static void loadHistory(SQLiteDatabase db,List<IdentityEvidence> facts,List<IdentityCorrection> history) {
        Set<UUID> ids=new HashSet<>();
        for(IdentityEvidence f:facts) ids.add(f.edition);
        try(Cursor c=query(db,"SELECT uuid,lower_key,higher_key,action,observed_facts,lamport,writer FROM identity_correction WHERE subject_kind='edition'")) {
            while(c.moveToNext()) {
                UUID a=uuid(c.getBlob(1)),b=uuid(c.getBlob(2));
                if(!ids.contains(a) && !ids.contains(b)) continue;
                if(!ids.contains(a) || !ids.contains(b)) throw new IllegalArgumentException("incomplete component");
                ByteBuffer data=ByteBuffer.wrap(c.getBlob(4));
                List<UUID> observed=new ArrayList<>();
                while(data.hasRemaining()) observed.add(new UUID(data.getLong(),data.getLong()));
                history.add(new IdentityCorrection(uuid(c.getBlob(0)),a,b,IdentityCorrection.Action.valueOf(c.getString(3)),
                    c.getLong(5),uuid(c.getBlob(6)),observed));
            }
        }
    }
    private static void exec(SQLiteDatabase db,String sql,Object... values) { db.execSQL(sql,values); }
    private static void root(SQLiteDatabase db,String table,long id,long representative,long rev) {
        exec(db,"INSERT OR REPLACE INTO "+table+"_root VALUES(?,?,?)",id,representative,rev);
    }
    /** Bound multi-row inserts for newly allocated subjects, below the API 23 variable limit. */
    private static final class Inserts {
        final String prefix;
        final List<Object> values=new ArrayList<>();
        final StringBuilder tuples=new StringBuilder();
        Inserts(String prefix) { this.prefix=prefix; }
        void add(Object... row) {
            if(tuples.length()>0) tuples.append(',');
            tuples.append("(?");
            for(int i=1;i<row.length;i++) tuples.append(",?");
            tuples.append(')');
            Collections.addAll(values,row);
        }
        void prepare(List<RunnableSql> batch) {
            if(!values.isEmpty()) batch.add(new RunnableSql(prefix+tuples,values.toArray()));
            tuples.setLength(0);
            values.clear();
        }
        void flush(SQLiteDatabase db) {
            if(!values.isEmpty()) exec(db,prefix+tuples,values.toArray());
            tuples.setLength(0);
            values.clear();
        }
    }
    private static final class RunnableSql {
        final String sql;
        final Object[] args;
        RunnableSql(String sql,Object... args) { this.sql=sql; this.args=args; }
    }
    private static byte[] descriptor(IdentityEvidence f) {
        return utf(MediaKeys.tuple("v2",f.primary,f.origin,f.creator,f.signature(),f.publication,f.anchors,
            f.title.original,MediaKeys.tuple(f.verifiedAliases.toArray(new String[0])),Long.toString(f.grant),
            f.adaptation==null?"":f.adaptation.toString()));
    }
    // A single incoming listing can be matched after restart without relying on
    // caller enumeration. Larger batches carry a complete affected component.
    static boolean expand(SQLiteDatabase db,List<IdentityEvidence> facts,long now) {
        if(facts.size()!=1) return true;
        IdentityEvidence seed=facts.get(0);
        if(!seed.live(now) || seed.rights!=IdentityEvidence.Rights.PUBLIC) return true;
        Set<Long> candidates=new LinkedHashSet<>();
        if(!seed.primary.isEmpty()) {
            byte[] prefix=utf(MediaKeys.tuple("v2",seed.primary));
            try(Cursor c=query(db,"SELECT listing_i FROM identity_evidence WHERE kind='edition' AND issuer_scope=? "+
                "AND normalized_value>=? AND normalized_value<? AND status='PUBLIC' AND expiry_ms>? LIMIT 26",
                seed.issuer,prefix,ProjectionCursor.successor(prefix),now)) {
                while(c.moveToNext()) candidates.add(c.getLong(0));
            }
        }
        Set<String> terms=new LinkedHashSet<>();
        terms.add(seed.title.strict);
        for(String alias:seed.verifiedAliases) terms.add(new TitleKeys(alias).strict);
        addTerms(terms,seed.title);
        for(String alias:seed.verifiedAliases) addTerms(terms,new TitleKeys(alias));
        for(String term:terms) {
            if(term.isEmpty()) continue;
            try(Cursor c=query(db,"SELECT listing_i FROM title_posting WHERE media=? AND term=? ORDER BY listing_i LIMIT 26",
                seed.medium.ordinal()+1,utf(term))) {
                while(c.moveToNext()) candidates.add(c.getLong(0));
            }
            if(candidates.size()>25) return false;
        }
        Set<UUID> seen=new HashSet<>();
        seen.add(seed.edition);
        for(long listing:candidates) {
            try(Cursor c=query(db,"SELECT w.uuid,e.uuid,s.source_key,l.catalog_scope,l.remote_key,v.issuer_scope,"+
                "v.normalized_value,v.revision,v.observed_ms,v.expiry_ms,s.generation FROM listing l "+
                "JOIN source s USING(source_i) JOIN identity_evidence v USING(listing_i) "+
                "JOIN edition e ON e.edition_i=l.original_edition_i JOIN work w USING(work_i) "+
                "WHERE l.listing_i=? AND w.media=? AND s.enabled=1 AND l.visibility='PUBLIC' AND v.kind='edition' "+
                "AND v.status='PUBLIC' AND v.revision=l.observed_revision AND v.observed_ms<=? AND v.expiry_ms>?",
                listing,seed.medium.ordinal()+1,now,now)) {
                if(!c.moveToFirst()) continue;
                UUID edition=uuid(c.getBlob(1));
                if(!seen.add(edition)) continue;
                if(seen.size()>25) return false;
                List<String> v=parts(text(c.getBlob(6)));
                if(v.size()!=11 || !"v2".equals(v.get(0))) return false;
                if(!Long.toString(c.getLong(10)).equals(v.get(9))) continue;
                List<String> signature=parts(v.get(4));
                if(signature.size()!=4) return false;
                MediaKeys.Listing key=new MediaKeys.Listing(c.getString(2),c.getString(3),text(c.getBlob(4)));
                List<ChapterSequence> chapters=new ArrayList<>();
                try(Cursor rows=query(db,"SELECT a.uuid,b.uuid,l.stable_key,a.sequence_revision,a.volume_key,"+
                    "c.volume_sort,a.lane,l.label,a.ordinal_millionths,a.part_key,l.source_sort,c.part_sort "+
                    "FROM listing_chapter l JOIN chapter a ON a.chapter_i=l.original_chapter_i "+
                    "JOIN chapter b ON b.chapter_i=l.active_chapter_i JOIN listing i USING(listing_i) "+
                    "LEFT JOIN chapter_card c ON c.edition_i=i.active_edition_i AND c.chapter_i=b.chapter_i "+
                    "WHERE l.listing_i=? ORDER BY l.source_sort,l.listing_chapter_i LIMIT 201",listing)) {
                    while(rows.moveToNext()) {
                        if(rows.isNull(5) || chapters.size()==200) return false;
                        ChapterOrdinal.Convention mode=rows.isNull(8)?ChapterOrdinal.Convention.UNKNOWN:
                            rows.getLong(11)==0?ChapterOrdinal.Convention.DECIMAL:ChapterOrdinal.Convention.DOT_PART;
                        ChapterOrdinal ordinal=ChapterOrdinal.parse(rows.getString(7),mode);
                        if(!Objects.equals(ordinal.millionths,rows.isNull(8)?null:Long.valueOf(rows.getLong(8))) ||
                            ordinal.part!=rows.getLong(11)) return false;
                        chapters.add(new ChapterSequence(edition,uuid(rows.getBlob(0)),uuid(rows.getBlob(1)),text(rows.getBlob(2)),
                            rows.getString(3),rows.getString(4),rows.getInt(5),ChapterSequence.Lane.valueOf(rows.getString(6)),
                            ordinal,rows.getString(9),rows.getInt(10)));
                    }
                }
                MediaKeys.Adaptation relation=null;
                if(!v.get(10).isEmpty()) {
                    List<String> link=parts(v.get(10));
                    if(link.size()!=3 || !"ADAPTATION".equals(link.get(0))) return false;
                    relation=new MediaKeys.Adaptation(MediaKeys.id(link.get(1)),MediaKeys.Medium.valueOf(link.get(2)));
                }
                facts.add(new IdentityEvidence(uuid(c.getBlob(0)),edition,seed.medium,key,v.get(7),c.getString(5),
                    v.get(2),c.getString(7),IdentityEvidence.Rights.PUBLIC,c.getLong(8),c.getLong(9),c.getLong(10),
                    v.get(1),v.get(3),signature.get(0),signature.get(1),signature.get(2),signature.get(3),v.get(5),v.get(6),
                    parts(v.get(8)),chapters,relation));
            }
        }
        return true;
    }
    private static String text(byte[] data) {
        String s=new String(data,java.nio.charset.StandardCharsets.UTF_8);
        if(!Arrays.equals(data,utf(s))) throw new IllegalArgumentException("utf8");
        return s;
    }
    private static List<String> parts(String tuple) {
        List<String> values=new ArrayList<>();
        for(int i=0;i<tuple.length();) {
            int sep=tuple.indexOf(':',i);
            if(sep<=i) throw new IllegalArgumentException("tuple");
            int n=Integer.parseInt(tuple.substring(i,sep));
            if(n<0 || n>tuple.length()-sep-1) throw new IllegalArgumentException("length");
            values.add(tuple.substring(sep+1,sep+1+n));
            i=sep+1+n;
        }
        return values;
    }
    static final class ChapterPlan {
        private static String placeholders(int count) {
            StringBuilder sql=new StringBuilder("?");
            while(--count>0) sql.append(",?");
            return sql.toString();
        }
        private List<RunnableSql> inserts;
        private final Map<UUID,Long> oldRoots=new HashMap<>(),oldListings=new HashMap<>();
        private final List<RunnableSql> remap=new ArrayList<>();
        private boolean completeRebind;
        // Reserve local row numbers speculatively. Plain INSERT and the graph
        // revision fence make a collision abort the whole activation.
        private boolean prepareNew(SQLiteDatabase db,List<IdentityEvidence> facts,IdentityResolver.Graph graph,
                                   long now,Map<UUID,Long> editions,Map<UUID,Long> listings,List<RunnableSql> delta) {
            long work=number(db,"SELECT max(work_i) FROM work");
            long edition=number(db,"SELECT max(edition_i) FROM edition");
            long listing=number(db,"SELECT max(listing_i) FROM listing");
            long evidence=number(db,"SELECT max(evidence_i) FROM identity_evidence");
            long next=revision(db)+1;
            Map<UUID,Long> works=new HashMap<>();
            Map<UUID,UUID> representatives=new HashMap<>();
            for(IdentityEvidence f:facts) {
                if(f.rights!=IdentityEvidence.Rights.PUBLIC || !f.live(now) || works.containsKey(f.work) ||
                    find(db,"work",f.work)!=0 || find(db,"edition",f.edition)!=0 ||
                    work==Long.MAX_VALUE || edition==Long.MAX_VALUE || listing==Long.MAX_VALUE || evidence==Long.MAX_VALUE) return false;
                works.put(f.work,++work); editions.put(f.edition,++edition); listings.put(f.edition,++listing);
                UUID component=graph.roots.get(f.edition), prior=representatives.get(component);
                if(prior==null || MediaKeys.compare(f.work,prior)<0) representatives.put(component,f.work);
                delta.add(new RunnableSql("INSERT INTO work VALUES(?,?,?,?)",work,bytes(f.work),f.medium.ordinal()+1,now));
                delta.add(new RunnableSql("INSERT INTO edition VALUES(?,?,?,?,?,?)",edition,bytes(f.edition),work,
                    f.language,f.form,utf(f.signature())));
            }
            Inserts postings=new Inserts("INSERT INTO title_posting VALUES");
            for(IdentityEvidence f:facts) {
                long source=number(db,"SELECT source_i FROM source WHERE source_key=?",f.listing.source);
                UUID component=graph.roots.get(f.edition);
                long id=listings.get(f.edition),root=editions.get(component);
                delta.add(new RunnableSql("INSERT INTO work_root VALUES(?,?,?)",works.get(f.work),works.get(representatives.get(component)),next));
                delta.add(new RunnableSql("INSERT INTO edition_root VALUES(?,?,?)",editions.get(f.edition),root,next));
                delta.add(new RunnableSql("INSERT INTO listing VALUES(?,?,?,?,?,?,?,'PUBLIC')",id,source,f.listing.scope,
                    utf(f.listing.item),editions.get(f.edition),root,f.revision));
                delta.add(new RunnableSql("INSERT INTO identity_evidence VALUES(?,?,'edition',?,?,?,?,?,'PUBLIC',?)",
                    ++evidence,id,f.issuer,descriptor(f),f.revision,f.observed,f.expiry,f.listing.scope));
                delta.add(new RunnableSql("INSERT INTO metadata_field VALUES(?,'title','und',?,?)",id,utf(f.title.original),evidence));
                Set<String> terms=new LinkedHashSet<>();
                addTerms(terms,f.title);
                for(String alias:f.verifiedAliases) addTerms(terms,new TitleKeys(alias));
                int index=0;
                for(String term:terms) if(!term.isEmpty()) {
                    postings.add(f.medium.ordinal()+1,utf(term),id,index++,0);
                    if(postings.values.size()>=800) postings.prepare(delta);
                }
            }
            postings.prepare(delta);
            return true;
        }
        // Only the identity writer mutates these bindings. The activation fence
        // compares the same revision and every grant before executing this delta.
        void prepareInsert(SQLiteDatabase db,List<IdentityEvidence> facts,IdentityResolver.Graph graph,long now) {
            if(completeRebind) return;
            List<RunnableSql> delta=new ArrayList<>();
            Map<UUID,Long> editions=new HashMap<>(), listings=new HashMap<>(), local=new HashMap<>(unchanged);
            Set<Long> included=new HashSet<>();
            if(unchanged.isEmpty()) {
                if(!prepareNew(db,facts,graph,now,editions,listings,delta)) return;
            } else for(IdentityEvidence f:facts) {
                if(!f.live(now) || f.rights!=IdentityEvidence.Rights.PUBLIC) return;
                try(Cursor c=query(db,"SELECT d.edition_i,l.listing_i FROM edition d JOIN work w USING(work_i) "+
                    "JOIN edition_root r USING(edition_i) JOIN edition a ON a.edition_i=r.root_i "+
                    "JOIN listing l ON l.original_edition_i=d.edition_i AND l.active_edition_i=r.root_i "+
                    "JOIN source s USING(source_i) JOIN identity_evidence v USING(listing_i) "+
                    "WHERE d.uuid=? AND w.uuid=? AND w.media=? AND a.uuid=? AND s.source_key=? "+
                    "AND l.catalog_scope=? AND l.remote_key=? AND l.visibility='PUBLIC' AND l.observed_revision=? "+
                    "AND v.kind='edition' AND v.issuer_scope=? AND v.normalized_value=? AND v.revision=l.observed_revision "+
                    "AND v.observed_ms=? AND v.expiry_ms=? AND v.status='PUBLIC'",
                    bytes(f.edition),bytes(f.work),f.medium.ordinal()+1,bytes(graph.roots.get(f.edition)),
                    f.listing.source,f.listing.scope,utf(f.listing.item),f.revision,f.issuer,descriptor(f),f.observed,f.expiry)) {
                    if(!c.moveToFirst()) return;
                    editions.put(f.edition,c.getLong(0)); listings.put(f.edition,c.getLong(1));
                    included.add(c.getLong(0));
                }
            }
            for(long e:included) try(Cursor c=query(db,"SELECT edition_i FROM edition_root WHERE root_i=(SELECT root_i FROM edition_root WHERE edition_i=?)",e)) {
                while(c.moveToNext()) if(!included.contains(c.getLong(0))) return;
            }
            long last=number(db,"SELECT max(chapter_i) FROM chapter");
            Inserts chapters=new Inserts("INSERT INTO chapter VALUES");
            Inserts roots=new Inserts("INSERT INTO chapter_root VALUES");
            Inserts bindings=new Inserts("INSERT INTO listing_chapter(listing_i,stable_key,original_chapter_i,active_chapter_i,source_sort,label,revision,availability) VALUES");
            Inserts cards=new Inserts("INSERT INTO chapter_card VALUES");
            for(IdentityEvidence f:facts) for(ChapterSequence c:f.chapters) {
                if(unchanged.containsKey(c.original)) continue;
                if(last==Long.MAX_VALUE) throw new IllegalStateException("chapter range");
                local.put(c.original,++last);
                chapters.add(last,bytes(c.original),editions.get(f.edition),c.volume,c.lane.name(),c.ordinal.millionths,c.partKey,new byte[0],c.sequence);
                if(chapters.values.size()>=720) chapters.prepare(delta);
            }
            chapters.prepare(delta);
            long next=revision(db)+1;
            for(IdentityEvidence f:facts) for(ChapterSequence c:f.chapters) {
                if(unchanged.containsKey(c.original)) continue;
                long id=local.get(c.original), active=local.get(targets.get(c.original));
                roots.add(id,active,next);
                bindings.add(listings.get(f.edition),utf(c.stableKey),id,active,c.rank,c.ordinal.label,f.revision,"unknown");
                long[] k=order.get(c.original);
                if(id==active) cards.add(editions.get(graph.roots.get(f.edition)),active,k[0],k[1],k[3],k[2],k[4],c.ordinal.label);
                if(bindings.values.size()>=640) {
                    roots.prepare(delta); bindings.prepare(delta); cards.prepare(delta);
                }
            }
            roots.prepare(delta); bindings.prepare(delta); cards.prepare(delta);
            inserts=Collections.unmodifiableList(delta);
        }
        final Map<UUID,UUID> targets=new HashMap<>();
        final Map<UUID,long[]> order=new HashMap<>();
        final Map<UUID,Long> unchanged=new HashMap<>();
        // The append path is valid only for a complete unchanged prefix of original
        // bindings in the same components. Any discrepancy takes the rebuild path.
        void inspect(SQLiteDatabase db,List<IdentityEvidence> facts,IdentityResolver.Graph graph) {
            Map<UUID,Long> existing=new HashMap<>(), unchangedRows=new HashMap<>();
            for(IdentityEvidence f:facts) {
                long e=find(db,"edition",f.edition);
                if(e==0) return;
                long er=number(db,"SELECT root_i FROM edition_root WHERE edition_i=?",e);
                oldRoots.put(f.edition,er);
                long proposedRoot=find(db,"edition",graph.roots.get(f.edition));
                long listing=number(db,"SELECT l.listing_i FROM listing l JOIN source s USING(source_i) "+
                    "WHERE s.source_key=? AND l.catalog_scope=? AND l.remote_key=? AND l.original_edition_i=? AND l.active_edition_i=?",
                    f.listing.source,f.listing.scope,utf(f.listing.item),e,er);
                if(listing==0) return;
                oldListings.put(f.edition,listing);
                Map<UUID,ChapterSequence> incoming=new HashMap<>();
                for(ChapterSequence c:f.chapters) incoming.put(c.original,c);
                try(Cursor rows=query(db,"SELECT a.uuid,b.uuid,a.chapter_i,l.stable_key,l.source_sort,l.label,l.revision,"+
                    "c.volume_sort,c.known_sort,c.ordinal_sort,c.lane_sort,c.part_sort,a.sequence_revision,a.volume_key,a.part_key,"+
                    "a.edition_i,r.root_i,l.active_chapter_i FROM listing_chapter l "+
                    "JOIN chapter a ON a.chapter_i=l.original_chapter_i JOIN chapter b ON b.chapter_i=l.active_chapter_i "+
                    "LEFT JOIN chapter_root r ON r.chapter_i=a.chapter_i "+
                    "LEFT JOIN chapter_card c ON c.edition_i=? AND c.chapter_i=b.chapter_i WHERE l.listing_i=? LIMIT 201",er,listing)) {
                    while(rows.moveToNext()) {
                        UUID original=uuid(rows.getBlob(0));
                        ChapterSequence c=incoming.get(original);
                        if(c==null || existing.size()>=200 || existing.put(original,rows.getLong(2))!=null ||
                           !Arrays.equals(utf(c.stableKey),rows.getBlob(3)) || c.rank!=rows.getInt(4) ||
                           !c.ordinal.label.equals(rows.getString(5)) || !f.revision.equals(rows.getString(6)) ||
                           !c.sequence.equals(rows.getString(12)) || !c.volume.equals(rows.getString(13)) ||
                           !c.partKey.equals(rows.getString(14)) || e!=rows.getLong(15) ||
                           rows.isNull(16) || rows.getLong(16)!=rows.getLong(17)) return;
                        for(int i=0;i<5;i++) if(rows.isNull(7+i) || rows.getLong(7+i)!=order.get(original)[i]) return;
                        if(targets.get(original).equals(uuid(rows.getBlob(1))) &&
                            er==proposedRoot) unchangedRows.put(original,rows.getLong(2));
                    }
                }
            }
            if(unchangedRows.size()==existing.size()) {
                unchanged.putAll(existing);
                return;
            }
            if(existing.size()!=targets.size()) return;
            List<RunnableSql> updates=new ArrayList<>(),remapCards=new ArrayList<>();
            // All original bindings are present and immutable. Prepare only changed
            // root rows and card placements. Preserve listing row IDs and availability.
            Inserts roots=new Inserts("INSERT OR REPLACE INTO chapter_root VALUES");
            Inserts cards=new Inserts("INSERT OR REPLACE INTO chapter_card VALUES");
            long rev=revision(db)+1;
            for(IdentityEvidence f:facts) {
                long dest=find(db,"edition",graph.roots.get(f.edition));
                if(dest==0) return;
                long listing=oldListings.get(f.edition);
                boolean changed=false;
                List<Object> removed=new ArrayList<>();
                for(ChapterSequence c:f.chapters) {
                    if(unchangedRows.containsKey(c.original)) continue;
                    long id=existing.get(c.original),target=existing.get(targets.get(c.original));
                    roots.add(id,target,rev);
                    changed=true;
                    removed.add(id);
                    long[] k=order.get(c.original);
                    if(id==target) cards.add(dest,id,k[0],k[1],k[3],k[2],k[4],c.ordinal.label);
                    if(cards.values.size()>=640) cards.prepare(remapCards);
                }
                if(changed) {
                    removed.add(oldRoots.get(f.edition));
                    remap.add(new RunnableSql("DELETE FROM chapter_card WHERE chapter_i IN ("+
                        placeholders(removed.size()-1)+") AND edition_i=?",removed.toArray()));
                    updates.add(new RunnableSql("UPDATE listing_chapter SET active_chapter_i=(SELECT root_i FROM chapter_root "+
                        "WHERE chapter_i=original_chapter_i) WHERE listing_i=? AND active_chapter_i<>(SELECT root_i FROM chapter_root "+
                        "WHERE chapter_i=original_chapter_i)",listing));
                }
            }
            roots.prepare(remap);
            remap.addAll(updates);
            cards.prepare(remapCards);
            remap.addAll(remapCards);
            unchanged.putAll(unchangedRows);
            completeRebind=true;
        }
        ChapterPlan(List<IdentityEvidence> facts,IdentityResolver.Graph graph) {
            Map<UUID,ChapterSequence> originals=new HashMap<>();
            for(IdentityEvidence f:facts) for(ChapterSequence c:f.chapters) {
                if(originals.put(c.original,c)!=null || graph.roots.containsKey(c.original))
                    throw new IllegalArgumentException("duplicate subject");
                order.put(c.original,c.sort());
            }
            for(ChapterSequence c:originals.values()) {
                ChapterSequence peer=originals.get(c.active);
                boolean supported=peer!=null && peer.active.equals(peer.original) &&
                    MediaKeys.compare(peer.original,c.original)<0 && !c.sequence.isEmpty() &&
                    graph.roots.get(peer.edition).equals(graph.roots.get(c.edition)) &&
                    c.sequence.equals(peer.sequence) && c.volume.equals(peer.volume) && c.lane==peer.lane &&
                    c.ordinal.millionths!=null && c.ordinal.millionths.equals(peer.ordinal.millionths) &&
                    c.partKey.equals(peer.partKey) && c.ordinal.part==peer.ordinal.part;
                targets.put(c.original,supported?c.active:c.original);
            }
        }
    }
    static final class OverBudget extends RuntimeException {}
    private static void checkBudget(long deadline) {
        if(System.nanoTime()>=deadline) throw new OverBudget();
    }
    static void publish(SQLiteDatabase db,List<IdentityEvidence> facts,List<IdentityCorrection> changes,
                        IdentityResolver.Graph graph,ChapterPlan plan,long rev,long now,long deadline) {
        if(plan.inserts!=null) {
            for(RunnableSql step:plan.inserts) {
                checkBudget(deadline);
                exec(db,step.sql,step.args);
            }
            checkBudget(deadline);
            return;
        }
        Map<UUID,UUID> works=new HashMap<>();
        Map<UUID,Long> local=new HashMap<>(plan.unchanged);
        Set<UUID> fresh=new HashSet<>();
        boolean allNew=true;
        for(IdentityEvidence f:facts) if(find(db,"edition",f.edition)!=0) allNew=false;
        long last=number(db,"SELECT max(chapter_i) FROM chapter");
        Inserts chapters=new Inserts("INSERT INTO chapter VALUES");
        for(IdentityEvidence f:facts) {
            UUID component=graph.roots.get(f.edition),prev=works.get(component);
            if(prev==null || MediaKeys.compare(f.work,prev)<0) works.put(component,f.work);
            int media=f.medium.ordinal()+1;
            exec(db,"INSERT OR IGNORE INTO work(uuid,media,created_ms) VALUES(?,?,?)",bytes(f.work),media,now);
            long w=find(db,"work",f.work);
            if(number(db,"SELECT media FROM work WHERE work_i=?",w)!=media) throw new IllegalArgumentException("medium");
            if(allNew || !plan.unchanged.isEmpty()) fresh.add(f.edition);
            exec(db,"INSERT OR IGNORE INTO edition(uuid,work_i,language,form,signature) VALUES(?,?,?,?,?)",
                bytes(f.edition),w,f.language,f.form,utf(f.signature()));
            long e=find(db,"edition",f.edition);
            if(number(db,"SELECT work_i FROM edition WHERE edition_i=?",e)!=w) throw new IllegalArgumentException("work");
            local.put(f.edition,e);
            for(ChapterSequence c:f.chapters) {
                if(plan.completeRebind || plan.unchanged.containsKey(c.original)) continue;
                checkBudget(deadline);
                if(fresh.contains(f.edition)) {
                    if(last==Long.MAX_VALUE) throw new IllegalStateException("chapter range");
                    local.put(c.original,++last);
                    chapters.add(last,bytes(c.original),e,c.volume,c.lane.name(),c.ordinal.millionths,c.partKey,new byte[0],c.sequence);
                    if(chapters.values.size()>=360) chapters.flush(db);
                    continue;
                }
                exec(db,"INSERT OR IGNORE INTO chapter(uuid,edition_i,volume_key,lane,ordinal_millionths,part_key,normalized_title,sequence_revision) VALUES(?,?,?,?,?,?,?,?)",
                    bytes(c.original),e,c.volume,c.lane.name(),c.ordinal.millionths,c.partKey,new byte[0],c.sequence);
                long id=find(db,"chapter",c.original);
                if(number(db,"SELECT edition_i FROM chapter WHERE chapter_i=?",id)!=e) throw new IllegalArgumentException("chapter");
                local.put(c.original,id);
            }
        }
        chapters.flush(db);
        Set<Long> included=new HashSet<>();
        for(IdentityEvidence f:facts) included.add(local.get(f.edition));
        for(long e:included) {
            try(Cursor c=query(db,"SELECT edition_i FROM edition_root WHERE root_i=(SELECT root_i FROM edition_root WHERE edition_i=?)",e)) {
                while(c.moveToNext()) if(!included.contains(c.getLong(0))) throw new IllegalArgumentException("partial split");
            }
        }
        // Clear the old projected placements before inserting any new ones. A split
        // must also remove non-aligned chapter cards formerly owned by the old root.
        if(!plan.completeRebind && plan.unchanged.isEmpty()) for(long edition:included)
            exec(db,"DELETE FROM chapter_card WHERE edition_i=?",edition);
        Inserts roots=new Inserts("INSERT INTO chapter_root VALUES");
        Inserts bindings=new Inserts("INSERT INTO listing_chapter(listing_i,stable_key,original_chapter_i,active_chapter_i,source_sort,label,revision,availability) VALUES");
        Inserts cards=new Inserts("INSERT OR REPLACE INTO chapter_card VALUES");
        Map<Long,byte[]> labels=new HashMap<>();
        for(IdentityEvidence f:facts) {
            checkBudget(deadline);
            UUID component=graph.roots.get(f.edition);
            long e=local.get(f.edition),er=local.get(component),w=find(db,"work",f.work),wr=find(db,"work",works.get(component));
            root(db,"edition",e,er,rev); root(db,"work",w,wr,rev);
            long listing=listing(db,f,e,er,now);
            exec(db,"DELETE FROM library_card WHERE work_i=?",w);
            exec(db,"INSERT OR REPLACE INTO stats_dirty_v3 SELECT day,? FROM stats_day WHERE work_i=?",rev,w);
            if(!labels.containsKey(wr) || w==wr) labels.put(wr,new byte[0]);
            if(w==wr && f.live(now) && f.rights==IdentityEvidence.Rights.PUBLIC) labels.put(wr,utf(f.title.strict));
            for(ChapterSequence c:f.chapters) {
                if(plan.completeRebind || plan.unchanged.containsKey(c.original)) continue;
                checkBudget(deadline);
                long id=local.get(c.original);
                long active=local.get(plan.targets.get(c.original));
                if(fresh.contains(f.edition)) {
                    roots.add(id,active,rev);
                    bindings.add(listing,utf(c.stableKey),id,active,c.rank,c.ordinal.label,f.revision,"unknown");
                    long[] key=plan.order.get(c.original);
                    if(active==id) cards.add(er,active,key[0],key[1],key[3],key[2],key[4],c.ordinal.label);
                    if(bindings.values.size()>=320) {
                        roots.flush(db); bindings.flush(db); cards.flush(db);
                    }
                    continue;
                }
                root(db,"chapter",id,active,rev);

                exec(db,"INSERT OR IGNORE INTO listing_chapter(listing_i,stable_key,original_chapter_i,active_chapter_i,source_sort,label,revision,availability) VALUES(?,?,?,?,?,?,?,?)",
                    listing,utf(c.stableKey),id,active,c.rank,c.ordinal.label,f.revision,"unknown");
                if(number(db,"SELECT original_chapter_i FROM listing_chapter WHERE listing_i=? AND stable_key=?",listing,utf(c.stableKey))!=id)
                    throw new IllegalArgumentException("rebind");
                exec(db,"UPDATE listing_chapter SET active_chapter_i=?,source_sort=?,label=?,revision=? WHERE listing_i=? AND stable_key=?",
                    active,c.rank,c.ordinal.label,f.revision,listing,utf(c.stableKey));
                long[] sort=plan.order.get(c.original);
                exec(db,"INSERT OR REPLACE INTO chapter_card VALUES(?,?,?,?,?,?,?,?)",
                    er,active,sort[0],sort[1],sort[3],sort[2],sort[4],c.ordinal.label);
            }
        }
        roots.flush(db); bindings.flush(db); cards.flush(db);
        if(plan.completeRebind) for(RunnableSql step:plan.remap) {
            checkBudget(deadline);
            exec(db,step.sql,step.args);
        }
        for(Map.Entry<Long,byte[]> label:labels.entrySet()) {
            String members=" FROM work_root r JOIN library_fact f USING(work_i) JOIN work w USING(work_i) WHERE r.root_i=? ";
            exec(db,"INSERT INTO library_card SELECT ?,media,category,(SELECT is_favorite"+members+
                "ORDER BY favorite_stamp DESC,w.uuid LIMIT 1),?"+members+"ORDER BY category_stamp DESC,w.uuid LIMIT 1",
                label.getKey(),label.getKey(),label.getValue(),label.getKey());
        }
        for(IdentityCorrection c:changes) {
            ByteBuffer observed=ByteBuffer.allocate(c.observed.size()*16);
            for(UUID id:c.observed) observed.put(bytes(id));
            exec(db,"INSERT INTO identity_correction VALUES(?,?,?,?,?,?,?,?,?)",bytes(c.id),"edition",bytes(c.low),
                bytes(c.high),c.action.name(),observed.array(),new byte[0],c.stamp,bytes(c.writer));
        }
        checkBudget(deadline);
    }
    private static long listing(SQLiteDatabase db,IdentityEvidence f,long edition,long active,long now) {
        long source=number(db,"SELECT source_i FROM source WHERE source_key=?",f.listing.source);
        byte[] remote=utf(f.listing.item);
        String status=f.live(now)?f.rights.name():"WITHDRAWN";
        exec(db,"INSERT OR IGNORE INTO listing(source_i,catalog_scope,remote_key,original_edition_i,active_edition_i,observed_revision,visibility) VALUES(?,?,?,?,?,?,?)",
            source,f.listing.scope,remote,edition,active,f.revision,status);
        long id=number(db,"SELECT listing_i FROM listing WHERE source_i=? AND catalog_scope=? AND remote_key=? AND original_edition_i=?",
            source,f.listing.scope,remote,edition);
        if(id==0) throw new IllegalArgumentException("listing");
        exec(db,"UPDATE listing SET active_edition_i=?,observed_revision=?,visibility=? WHERE listing_i=?",active,f.revision,status,id);
        if("PUBLIC".equals(status) && number(db,"SELECT 1 FROM identity_evidence WHERE listing_i=? "+
            "AND kind='edition' AND issuer_scope=? AND normalized_value=? AND revision=? AND observed_ms=? "+
            "AND expiry_ms=? AND status='PUBLIC' AND policy=?",id,f.issuer,descriptor(f),f.revision,
            f.observed,f.expiry,f.listing.scope)==1) return id;
        exec(db,"DELETE FROM title_posting WHERE listing_i=?",id);
        exec(db,"DELETE FROM metadata_field WHERE listing_i=? AND field='title' AND locale='und'",id);
        exec(db,"DELETE FROM identity_evidence WHERE listing_i=? AND kind='edition'",id);
        if(!"PUBLIC".equals(status) && !"SCOPED".equals(status)) return id;
        byte[] value=descriptor(f);
        exec(db,"INSERT INTO identity_evidence(listing_i,kind,issuer_scope,normalized_value,revision,observed_ms,expiry_ms,status,policy) VALUES(?,'edition',?,?,?,?,?,?,?)",
            id,f.issuer,value,f.revision,f.observed,f.expiry,status,f.listing.scope);
        if(!"PUBLIC".equals(status)) return id;
        long evidence=number(db,"SELECT last_insert_rowid()");
        exec(db,"INSERT INTO metadata_field VALUES(?,'title','und',?,?)",id,utf(f.title.original),evidence);
        Set<String> terms=new LinkedHashSet<>();
        addTerms(terms,f.title);
        for(String alias:f.verifiedAliases) addTerms(terms,new TitleKeys(alias));
        int index=0;
        for(String term:terms) if(!term.isEmpty()) exec(db,"INSERT INTO title_posting VALUES(?,?,?,?,?)",
            f.medium.ordinal()+1,utf(term),id,index++,0);
        return id;
    }
    private static void addTerms(Set<String> terms,TitleKeys title) {
        terms.add(title.strict); terms.add(title.latinCandidate);
        Collections.addAll(terms,title.tokens.split(" "));
    }
}






