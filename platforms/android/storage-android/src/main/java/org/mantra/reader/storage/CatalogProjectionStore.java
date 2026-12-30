package org.mantra.reader.storage;
import android.database.*;
import android.database.sqlite.SQLiteDatabase;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.Future;
import org.mantra.domain.data.*;
import org.mantra.domain.identity.*;
import static org.mantra.reader.storage.IdentitySql.*;
import static org.mantra.reader.storage.ReceiptTable.bytes;

final class CatalogProjectionStore implements CatalogReader {
    private final AndroidScopedStore store;
    CatalogProjectionStore(AndroidScopedStore store) { this.store=store; }
    private static final String[] ORDER={"volume_sort","known_sort","ordinal_sort","lane_sort","part_sort","chapter_i"};
    private static final String LIVE=" AND s.enabled=1 AND s.source_key=? AND s.generation=? AND l.catalog_scope=? "+
        "AND l.visibility='PUBLIC' AND EXISTS(SELECT 1 FROM identity_evidence e WHERE e.listing_i=l.listing_i "+
        "AND e.kind='edition' AND e.revision=l.observed_revision AND e.status='PUBLIC' AND e.expiry_ms>?) ";

    public Future<StoreResult<Page>> page(Query q,ProjectionCursor cursor,int limit) {
        return store.dispatch(false,db->{
            ScopeCapability cap=store.scope();
            if(limit<1 || limit>40 || cursor!=null && (cursor.scope!=cap || !cursor.fingerprint.equals(q.fingerprint())))
                return StoreResult.error(cap,StoreResult.Code.INVALID,"cursor",0);
            long rev=revision(db);
            boolean scoped=q.view==View.CHAPTERS || q.view==View.PREFIX;
            if(scoped && number(db,"SELECT enabled FROM source WHERE source_key=? AND generation=?",q.source,q.grant)!=1)
                return StoreResult.error(cap,StoreResult.Code.DENIED,"grant",rev);
            Batch batch=new Batch(q,rev,limit,cap);
            ProjectionCursor start=cursor;
            if(cursor!=null && cursor.revision!=rev) {
                start=batch.reanchor(db,cursor);
                if(start==null) return StoreResult.error(cap,StoreResult.Code.CONFLICT,"AnchorMissing",rev);
            }
            if(q.view==View.CHAPTERS) batch.chapters(db,start);
            else if(q.view==View.PREFIX) batch.prefix(db,start);
            else batch.library(db,start);
            boolean pending=pending(db);
            if(revision(db)!=rev || scoped && number(db,"SELECT enabled FROM source WHERE source_key=? AND generation=?",q.source,q.grant)!=1)
                return StoreResult.error(cap,StoreResult.Code.CONFLICT,"changed",rev);
            return StoreResult.ok(cap,new Page(batch.rows,batch.rows.size()==limit?batch.last:null,pending),rev);
        });
    }

    private static final class Batch {
        final Query q;
        final long rev;
        final int limit,media;
        final ScopeCapability cap;
        final List<Row> rows=new ArrayList<>();
        ProjectionCursor last;
        Batch(Query q,long rev,int limit,ScopeCapability cap) {
            this.q=q; this.rev=rev; this.limit=limit; this.cap=cap; media=q.medium.ordinal()+1;
        }
        ProjectionCursor reanchor(SQLiteDatabase db,ProjectionCursor old) {
            long now=System.currentTimeMillis();
            if(q.view==View.CHAPTERS) {
                try(Cursor c=query(db,"SELECT c.chapter_i,c.volume_sort,c.known_sort,c.ordinal_sort,c.lane_sort,c.part_sort "+
                    "FROM chapter o JOIN chapter_root r ON r.chapter_i=o.chapter_i "+
                    "JOIN chapter_card c ON c.chapter_i=r.root_i JOIN edition_root er ON er.root_i=c.edition_i "+
                    "JOIN edition e ON e.edition_i=er.edition_i JOIN work w USING(work_i) "+
                    "JOIN listing_chapter lc ON lc.active_chapter_i=c.chapter_i AND lc.original_chapter_i=o.chapter_i "+
                    "JOIN listing l USING(listing_i) JOIN source s USING(source_i) "+
                    "WHERE o.uuid=? AND e.uuid=? AND w.media=? AND l.active_edition_i=c.edition_i"+LIVE+" LIMIT 1",
                    bytes(old.anchor),bytes(q.edition),media,q.source,q.grant,q.catalog,now)) {
                    if(!c.moveToFirst()) return null;
                    long[] tuple=new long[5];
                    for(int i=0;i<5;i++) tuple[i]=c.getLong(i+1);
                    return new ProjectionCursor(cap,rev,q.fingerprint(),new byte[0],tuple,c.getLong(0),old.anchor);
                }
            }
            if(q.view==View.PREFIX) {
                if(number(db,"SELECT 1 FROM title_posting p JOIN listing l USING(listing_i) JOIN source s USING(source_i) "+
                    "JOIN edition e ON e.edition_i=l.original_edition_i JOIN work w USING(work_i) "+
                    "WHERE p.media=? AND p.term=? AND p.listing_i=? AND w.uuid=?"+LIVE,
                    media,old.key(),old.row,bytes(old.anchor),q.source,q.grant,q.catalog,now)!=1) return null;
                return new ProjectionCursor(cap,rev,q.fingerprint(),old.key(),old.tuple(),old.row,old.anchor);
            }
            boolean favorite=q.view==View.FAVORITES;
            try(Cursor c=query(db,"SELECT c.work_i,c.sort_key FROM work w JOIN work_root r USING(work_i) "+
                "JOIN library_card c ON c.work_i=r.root_i WHERE w.uuid=? AND c.media=? AND c."+
                (favorite?"is_favorite":"category")+"=?",bytes(old.anchor),media,favorite?1:q.category)) {
                if(!c.moveToFirst()) return null;
                return new ProjectionCursor(cap,rev,q.fingerprint(),c.getBlob(1),old.tuple(),c.getLong(0),old.anchor);
            }
        }
        void library(SQLiteDatabase db,ProjectionCursor cursor) {
            boolean favorite=q.view==View.FAVORITES;
            String head="SELECT w.uuid,w.uuid,'',c.sort_key,c.work_i FROM library_card c JOIN work w USING(work_i) "+
                "WHERE c.media=? AND c."+(favorite?"is_favorite":"category")+"=? ";
            String order=" ORDER BY c.sort_key,c.work_i LIMIT ?";
            int value=favorite?1:q.category;
            if(cursor==null) read(db,head+order,media,value);
            else {
                read(db,head+"AND c.sort_key=? AND c.work_i>?"+order,media,value,cursor.key(),cursor.row);
                read(db,head+"AND c.sort_key>?"+order,media,value,cursor.key());
            }
        }
        void prefix(SQLiteDatabase db,ProjectionCursor cursor) {
            byte[] lower=q.prefix.getBytes(StandardCharsets.UTF_8), high=ProjectionCursor.successor(lower);
            String head="SELECT w.uuid,o.uuid,m.payload,p.term,p.listing_i,l.remote_key FROM title_posting p "+
                "CROSS JOIN listing l ON p.listing_i=l.listing_i JOIN source s USING(source_i) "+
                "JOIN edition d ON d.edition_i=l.original_edition_i JOIN work o ON o.work_i=d.work_i "+
                "JOIN work_root r ON r.work_i=o.work_i JOIN work w ON w.work_i=r.root_i "+
                "JOIN metadata_field m ON m.listing_i=l.listing_i AND m.field='title' AND m.locale='und' "+
                "WHERE p.media=? AND p.term";
            String tail=LIVE+" ORDER BY p.term,p.listing_i,p.alias_index LIMIT ?";
            long now=System.currentTimeMillis();
            if(cursor!=null) read(db,head+"=? AND p.listing_i>?"+tail,media,cursor.key(),cursor.row,q.source,q.grant,q.catalog,now);
            read(db,head+(cursor==null?">=":">")+"? AND p.term<?"+tail,media,cursor==null?lower:cursor.key(),high,q.source,q.grant,q.catalog,now);
        }
        void chapters(SQLiteDatabase db,ProjectionCursor cursor) {
            long edition=number(db,"SELECT r.root_i FROM edition e JOIN edition_root r USING(edition_i) "+
                "JOIN work w USING(work_i) WHERE e.uuid=? AND w.media=?",bytes(q.edition),media);
            String head="SELECT ch.uuid,orig.uuid,lc.label,X'',c.chapter_i,l.remote_key,c.volume_sort,c.known_sort,"+
                "c.ordinal_sort,c.lane_sort,c.part_sort FROM chapter_card c CROSS JOIN chapter ch ON ch.chapter_i=c.chapter_i "+
                "JOIN listing_chapter lc ON lc.active_chapter_i=c.chapter_i JOIN chapter orig ON orig.chapter_i=lc.original_chapter_i "+
                "JOIN listing l USING(listing_i) JOIN source s USING(source_i) WHERE c.edition_i=? ";
            String tail=LIVE+" ORDER BY c.volume_sort,c.known_sort,c.ordinal_sort,c.lane_sort,c.part_sort,c.chapter_i LIMIT ?";
            long now=System.currentTimeMillis();
            if(cursor==null) { read(db,head+tail,edition,q.source,q.grant,q.catalog,now); return; }
            long[] values=cursor.tuple();
            for(int diff=5;diff>=0 && rows.size()<limit;diff--) {
                StringBuilder seek=new StringBuilder(head);
                List<Object> args=new ArrayList<>(); args.add(edition);
                for(int i=0;i<=diff;i++) {
                    seek.append("AND c.").append(ORDER[i]).append(i==diff?">? ":"=? ");
                    args.add(i==5?cursor.row:values[i]);
                }
                Collections.addAll(args,q.source,q.grant,q.catalog,now);
                read(db,seek+tail,args.toArray());
            }
        }
        void read(SQLiteDatabase db,String sql,Object... args) {
            if(rows.size()==limit) return;
            Object[] params=Arrays.copyOf(args,args.length+1);
            params[args.length]=limit-rows.size();
            try(Cursor c=query(db,sql,params)) {
                while(c.moveToNext()) {
                    UUID root=uuid(c.getBlob(0)),original=uuid(c.getBlob(1));
                    MediaKeys.Listing listing=c.getColumnCount()>5?
                        new MediaKeys.Listing(q.source,q.catalog,new String(c.getBlob(5),StandardCharsets.UTF_8)):null;
                    String label=q.view==View.PREFIX?new String(c.getBlob(2),StandardCharsets.UTF_8):c.getString(2);
                    rows.add(new Row(root,original,label,listing));
                    long[] tuple=new long[5];
                    if(q.view==View.CHAPTERS) for(int i=0;i<5;i++) tuple[i]=c.getLong(6+i);
                    last=new ProjectionCursor(cap,rev,q.fingerprint(),c.getBlob(3),tuple,c.getLong(4),original);
                }
            }
        }
    }
}
