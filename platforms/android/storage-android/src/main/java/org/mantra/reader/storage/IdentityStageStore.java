package org.mantra.reader.storage;
import android.database.Cursor;
import android.database.sqlite.*;
import java.io.*;
import java.nio.ByteBuffer;
import java.security.*;
import java.util.*;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import org.mantra.domain.data.*;
import org.mantra.domain.identity.*;
import static org.mantra.reader.storage.IdentitySql.*;
import static org.mantra.reader.storage.ReceiptTable.bytes;

final class IdentityStageStore implements IdentityWriter {
    private final AndroidScopedStore store;
    private final ScopeDirectories dirs;
    private final StoreDispatcher queue;
    private volatile long transactionNanos;
    public long lastActivationNanos() { return transactionNanos; }
    private final AtomicBoolean busy=new AtomicBoolean();
    IdentityStageStore(AndroidScopedStore store,ScopeDirectories dirs,StoreDispatcher queue) {
        this.store=store; this.dirs=dirs; this.queue=queue;
    }
    private static byte[] digest(long rev,List<IdentityEvidence> facts,List<IdentityCorrection> changes) throws Exception {
        MessageDigest hash=MessageDigest.getInstance("SHA-256");
        try(DataOutputStream out=new DataOutputStream(new DigestOutputStream(new OutputStream(){
            public void write(int b) {}
            public void write(byte[] b,int off,int len) {}
        },hash))) {
            out.writeUTF("identity.v1"); out.writeLong(rev); out.writeInt(facts.size());
            for(IdentityEvidence f:facts) {
                for(Object v:new Object[]{f.work,f.edition,f.medium,f.listing,f.title.original,f.issuer,f.origin,f.revision,
                    f.rights,f.observed,f.expiry,f.grant,f.primary,f.creator,f.signature(),f.publication,f.anchors})
                    out.writeUTF(v.toString());
                if(f.adaptation!=null) {
                    out.writeInt(-1);
                    out.writeUTF(f.adaptation.toString());
                }
                out.writeInt(f.verifiedAliases.size());
                for(String alias:f.verifiedAliases) out.writeUTF(alias);
                out.writeInt(f.chapters.size());
                for(ChapterSequence c:f.chapters) {
                    for(Object v:new Object[]{c.original,c.active,c.stableKey,c.sequence,c.volume,c.volumeSort,c.lane,
                        c.ordinal.label,c.partKey,c.rank,Arrays.toString(c.sort())}) out.writeUTF(v.toString());
                }
            }
            for(IdentityCorrection c:changes) {
                out.writeUTF(c.id.toString()); out.writeUTF(c.pair()); out.writeUTF(c.action.name());
                out.writeLong(c.stamp); out.writeUTF(c.writer.toString()); out.writeUTF(c.observed.toString());
            }
        }
        return hash.digest();
    }
    public Future<StoreResult<Publication>> apply(UUID command,List<IdentityEvidence> assertions,
            List<IdentityCorrection> corrections,long expected) {
        MediaKeys.require(command);
        List<IdentityEvidence> facts=new ArrayList<>(assertions);
        List<IdentityCorrection> changes=new ArrayList<>(corrections);
        ScopeCapability cap=dirs.cap;
        return queue.submit(cap,false,true,()->{
            if(!busy.compareAndSet(false,true)) return StoreResult.error(cap,StoreResult.Code.RETRYABLE,"busy",expected);
            try {
                transactionNanos=0;
                byte[] hash=digest(expected,facts,changes);
                List<IdentityCorrection> history=new ArrayList<>();
                StoreResult<Publication> check=store.<Publication>inspectIdentity(db->{
                    StoreResult<Publication> prior=fence(db,command,hash,expected);
                    if(prior!=null) return prior;
                    if(!IdentitySql.expand(db,facts,System.currentTimeMillis()))
                        return StoreResult.error(cap,StoreResult.Code.NEEDS_ACTION,"candidate-review",expected);
                    IdentitySql.loadHistory(db,facts,history);
                    return StoreResult.ok(cap,null,expected);
                }).get();
                if(check.code!=StoreResult.Code.OK) return check;
                if(check.value!=null) {
                    cleanup(command,check.revision);
                    return check;
                }
                history.addAll(changes);
                long now=System.currentTimeMillis();
                IdentityResolver.Graph graph=IdentityResolver.resolve(facts,history,now);
                for(IdentityCorrection c:changes) if(!graph.roots.containsKey(c.low)||!graph.roots.containsKey(c.high))
                    return StoreResult.error(cap,StoreResult.Code.INVALID,"pair",expected);
                IdentitySql.ChapterPlan plan=new IdentitySql.ChapterPlan(facts,graph);
                int size=0;
                for(IdentityEvidence f:facts) size+=1+f.chapters.size()+f.verifiedAliases.size();
                final boolean staged=size>20;
                if(staged) {
                    if(size<=220 && graph.roots.size()==facts.size()) {
                        StoreResult<Boolean> inspection=store.<Boolean>inspectIdentity(db->{
                            if(revision(db)!=expected) return StoreResult.error(cap,StoreResult.Code.CONFLICT,"revision",revision(db));
                            plan.inspect(db,facts,graph);
                            if(changes.isEmpty()) plan.prepareInsert(db,facts,graph,now);
                            return StoreResult.ok(cap,true,expected);
                        }).get();
                        if(inspection.code!=StoreResult.Code.OK)
                            return StoreResult.error(cap,inspection.code,inspection.reason,inspection.revision);
                    }
                    StoreResult<Publication> stage=stage(command,expected,hash,graph,plan,facts);
                    if(stage.code!=StoreResult.Code.OK || stage.value!=null) return stage;
                }
                AndroidScopedStore.Timing timing=new AndroidScopedStore.Timing();
                StoreResult<Publication> result=store.<Publication>dispatch(true,db->{
                    StoreResult<Publication> prior=fence(db,command,hash,expected);
                    if(prior!=null) return prior;
                    long started=timing.start;
                    long at=System.currentTimeMillis();
                    if(staged && number(db,"SELECT 1 FROM db_meta WHERE key='identity.pending' AND value=?",bytes(command))!=1)
                        return StoreResult.error(cap,StoreResult.Code.CONFLICT,"stage",expected);
                    for(IdentityEvidence f:facts) {
                        if(f.live(now)!=f.live(at) || number(db,"SELECT enabled FROM source WHERE source_key=? AND generation=?",
                            f.listing.source,f.grant)!=1) return StoreResult.error(cap,StoreResult.Code.DENIED,"grant",expected);
                    }
                    try {
                        IdentitySql.publish(db,facts,changes,graph,plan,expected+1,at,
                            staged?started+25000000L:Long.MAX_VALUE);
                    } catch(IdentitySql.OverBudget timeout) {
                        return StoreResult.error(cap,StoreResult.Code.RETRYABLE,"pending-budget",expected);
                    }
                    meta(db,"revision",expected+1);
                    db.execSQL("DELETE FROM db_meta WHERE key='identity.pending'");
                    ReceiptTable.insert(db,command,hash);
                    if(staged && System.nanoTime()-started>=25000000L)
                        return StoreResult.error(cap,StoreResult.Code.RETRYABLE,"pending-budget",expected);
                    return StoreResult.ok(cap,new Publication(command,false,false,graph),expected+1);
                },timing).get();
                transactionNanos=timing.elapsed;
                if(result.code==StoreResult.Code.OK && result.value!=null) cleanup(command,result.revision);
                return result;
            } catch(IllegalArgumentException invalid) {
                return StoreResult.error(cap,StoreResult.Code.INVALID,"evidence",expected);
            } finally { busy.set(false); }
        });
    }
    private void cleanup(UUID command,long revision) throws Exception {
        // An interrupted cleanup is safe to repeat after verifying the receipt.
        dirs.authority.fenced(dirs.cap,()->{
            File file=new File(dirs.root(),"identity_stage_v1.sqlite");
            if(file.exists()) try(SQLiteDatabase scratch=SQLiteDatabase.openOrCreateDatabase(file,null)) {
                scratch.execSQL("DELETE FROM prospective WHERE operation=? OR base_revision<?",new Object[]{bytes(command),revision});
            } catch(SQLiteException ignored) {
                // Scratch is disposable. The committed result must remain observable.
            }
            return null;
        });
    }
    private StoreResult<Publication> fence(SQLiteDatabase db,UUID op,byte[] hash,long expected) {
        long rev=revision(db);
        StoreResult<CommandReceipt> receipt=ReceiptTable.lookup(db,dirs.cap,op,hash);
        if(receipt!=null) return receipt.code==StoreResult.Code.OK?
            StoreResult.ok(dirs.cap,new Publication(op,true,false,new IdentityResolver.Graph()),rev):
            StoreResult.error(dirs.cap,receipt.code,"receipt",rev);
        return rev==expected?null:StoreResult.error(dirs.cap,StoreResult.Code.CONFLICT,"revision",rev);
    }
    private StoreResult<Publication> stage(UUID op,long base,byte[] hash,IdentityResolver.Graph graph,IdentitySql.ChapterPlan plan,
                                          List<IdentityEvidence> facts) throws Exception {
        ScopeCapability cap=dirs.cap;
        List<UUID> ids=new ArrayList<>(), roots=new ArrayList<>();
        for(IdentityEvidence f:facts) {
            ids.add(f.edition); roots.add(graph.roots.get(f.edition));
            for(ChapterSequence c:f.chapters) { ids.add(c.original); roots.add(plan.targets.get(c.original)); }
        }
        StoreResult<Publication> begin=store.<Publication>dispatch(true,db->{
            StoreResult<Publication> stale=fence(db,op,hash,base);
            if(stale!=null) return stale;
            meta(db,"pending",bytes(op));
            return StoreResult.ok(cap,null,base);
        }).get();
        if(begin.code!=StoreResult.Code.OK || begin.value!=null) return begin;
        File folder=dirs.root();
        if(folder.getUsableSpace()<65L*1024*1024) return StoreResult.error(cap,StoreResult.Code.RETRYABLE,"reserve",base);
        try(SQLiteDatabase scratch=SQLiteDatabase.openOrCreateDatabase(new File(folder,"identity_stage_v1.sqlite"),null);
            Scanner input=new Scanner(dirs.context.getAssets().open("db/identity_stage_v1.sql"),"UTF-8")) {
            scratch.execSQL(input.useDelimiter("\\A").next());
            scratch.execSQL("DELETE FROM prospective WHERE operation<>? OR base_revision<>? OR digest<>? OR epoch<>?",
                new Object[]{bytes(op),base,hash,cap.generation});
            int frontier=0;
            try(Cursor c=query(scratch,"SELECT frontier,subject,root FROM prospective ORDER BY frontier")) {
                while(c.moveToNext() && c.getInt(0)==frontier && frontier<ids.size() &&
                    uuid(c.getBlob(1)).equals(ids.get(frontier)) && uuid(c.getBlob(2)).equals(roots.get(frontier))) frontier++;
            }
            scratch.execSQL("DELETE FROM prospective WHERE frontier>=?",new Object[]{frontier});
            while(frontier<ids.size()) {
                final int start=frontier;
                StoreResult<Integer> slice=queue.submit(cap,true,true,()->dirs.authority.fenced(cap,()->{
                    scratch.beginTransaction();
                    try {
                        int i=start;
                        StoreDispatcher.Budget budget=new StoreDispatcher.Budget();
                        while(i<ids.size() && budget.next()) {
                            scratch.execSQL("INSERT INTO prospective VALUES(?,?,?,?,?,?,?)",
                                new Object[]{bytes(op),base,hash,cap.generation,i,bytes(ids.get(i)),bytes(roots.get(i))});
                            i++;
                        }
                        scratch.setTransactionSuccessful();
                        return StoreResult.ok(cap,i,base);
                    } finally { scratch.endTransaction(); }
                })).get();
                if(slice.code!=StoreResult.Code.OK) return StoreResult.error(cap,slice.code,"slice",base);
                frontier=slice.value;
            }
            if(number(scratch,"SELECT count(*) FROM prospective")!=ids.size()) throw new IOException("frontier");
        }
        // Never switch a large component through an unqualified live transaction.
        return ids.size()-plan.unchanged.size()>200?StoreResult.ok(cap,new Publication(op,false,true,new IdentityResolver.Graph()),base):begin;
    }
}




