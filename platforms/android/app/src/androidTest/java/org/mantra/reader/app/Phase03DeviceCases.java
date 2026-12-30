package org.mantra.reader.app;

import android.app.Instrumentation;
import android.content.*;
import android.database.*;
import android.database.sqlite.*;
import android.os.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import org.json.*;
import org.mantra.domain.data.*;
import org.mantra.domain.identity.*;
import org.mantra.reader.storage.*;
import static org.mantra.domain.identity.MediaKeys.Medium.*;
import static org.mantra.domain.identity.SourceCoverage.*;

final class Phase03DeviceCases {
    private final Instrumentation runner;
    private final ScopeAuthority authority=new ScopeAuthority();
    private final StoreDispatcher queue=new StoreDispatcher();
    Phase03DeviceCases(Instrumentation runner) { this.runner=runner; }
    private static void check(boolean ok,String message) { if(!ok) throw new AssertionError(message); }
    private final class Fixture extends ContextWrapper implements ScopeDirectories.Registry {
        volatile boolean interruptStage;
        final File folder;
        Fixture(String id) {
            super(runner.getTargetContext());
            folder=new File(super.getNoBackupFilesDir(),"qa03-"+id);
            check(folder.isDirectory() || folder.mkdir(),"fixture");
        }
        public Context getApplicationContext() { return this; }
        public File getNoBackupFilesDir() {
            if(interruptStage) {
                android.os.Process.killProcess(android.os.Process.myPid());
                throw new AssertionError("cut");
            }
            return folder;
        }
        public boolean registered(ScopeAuthority a) { return a==authority; }
        ScopeDirectories open() {
            return new ScopeDirectories(this,authority,authority.issue(ScopeCapability.Kind.ORDINARY));
        }
    }
    private String asset(String file) throws Exception {
        try(Scanner sc=new Scanner(runner.getContext().getAssets().open("identity/"+file),"UTF-8")) {
            return sc.useDelimiter("\\A").next();
        }
    }
    private static UUID id(int i) { return new UUID(0x4000,Long.MIN_VALUE+i); }
    private static ChapterSequence chapter(int source,int i) {
        return new ChapterSequence(id(source),id(100*source+i),id(100+i),"item"+i,"r","v",1,ChapterSequence.Lane.MAIN,
            ChapterOrdinal.parse(""+i,ChapterOrdinal.Convention.DECIMAL),"",i);
    }
    private static IdentityEvidence fact(JSONObject o,int n,int count) throws Exception {
        List<ChapterSequence> chapters=new ArrayList<>();
        for(int i=1;i<=count;i++) chapters.add(chapter(n,i));
        return new IdentityEvidence(id(10+n),id(n),MediaKeys.Medium.valueOf(o.getString("medium")),
            new MediaKeys.Listing(o.getJSONArray("sources").getString(n-1),"public","item"+n),o.getString("title"),
            "synthetic","feed"+n,"r",IdentityEvidence.Rights.PUBLIC,0,Long.MAX_VALUE,1,
            "","synthetic author","en","original","serial","main","synthetic-work","",
            Arrays.asList("雪"+n),chapters);
    }
    private static <T> StoreResult<T> ok(Future<StoreResult<T>> f) throws Exception {
        StoreResult<T> r=f.get(60,TimeUnit.SECONDS);
        check(r.code==StoreResult.Code.OK,r.code+" "+r.reason);
        return r;
    }
    private static long number(SQLiteDatabase db,String sql) { return DatabaseUtils.longForQuery(db,sql,null); }
    private static CatalogReader.Query query(CatalogReader.View view,IdentityEvidence a) {
        return new CatalogReader.Query(view,a.medium,1,a.edition,"雪",a.listing.source,"public",1,1);
    }
    private void identity(Bundle status) throws Exception {
        for(String line:asset("title-vectors.tsv").split("\\r?\\n")) {
            String[] fields=line.split("\\t");
            check(new TitleKeys(fields[0]).strict.equals(fields[1]),"unicode "+line);
        }
        int count=0;
        try(BufferedReader reader=new BufferedReader(new InputStreamReader(
            runner.getContext().getAssets().open("NormalizationTest.txt"),"UTF-8"))) {
            for(String line;(line=reader.readLine())!=null;) {
                if(line.isEmpty() || Character.digit(line.charAt(0),16)<0) continue;
                String[] fields=line.split(";");
                for(int i=0;i<5;i++) {
                    StringBuilder b=new StringBuilder();
                    for(String cp:fields[i].split(" ")) b.appendCodePoint(Integer.parseInt(cp,16));
                    fields[i]=b.toString();
                }
                for(int i=0;i<5;i++) check(TitleKeys.nfc(fields[i]).equals(fields[i<3?1:3]),"NFC "+count);
                count++;
            }
        }
        check(count>18000,"corpus");
        status.putInt("normalization",count);
        check(new JSONObject(asset("permutations.json")).getJSONArray("orders").length()==6,"orders");
    }
    private void chapterCases(JSONObject o) throws Exception {
        List<Source> sources=new ArrayList<>();
        for(int n:new int[]{23,25,24}) {
            List<Unit> units=new ArrayList<>();
            for(int i=1;i<=n;i++) units.add(new Unit(id(100+i).toString(),1,1,Access.LOCAL,true));
            units.add(units.get(0));
            sources.add(new Source("s"+n,n,State.MATCHED,"rev",1,0,10,true,null,units));
        }
        List<Row> ranked=rank(sources,1);
        check(ranked.get(0).star()==Star.DEFINITIVE && ranked.get(1).deficit()==-1 && ranked.get(2).deficit()==-2,"counts");
        sources.add(new Source("preferred",0,State.MATCHED,"rev",1,0,10,true,null,Arrays.asList(
            new Unit(id(120).toString(),1,1,Access.LOCAL,true),new Unit(id(124).toString(),1,1,Access.LOCAL,true))));
        ranked=rank(sources,1);
        for(int i=20;i<24;i++) {
            GapDecision d=GapDecision.check(id(100+i),id(124),ranked.get(3),ranked,fact(o,1,25).chapters,true,false,1);
            check(i==23?d.kind==GapDecision.Kind.NORMAL:id(101+i).equals(d.missing),"gap");
        }
    }
    private static String hash(SQLiteDatabase db) throws Exception {
        java.security.MessageDigest digest=java.security.MessageDigest.getInstance("SHA-256");
        for(String table:new String[]{"library_fact","preferred_source_v3","reader_progress","bookmark","content_unit"}) {
            try(Cursor c=db.rawQuery("SELECT * FROM "+table+" ORDER BY 1",null)) {
                while(c.moveToNext()) for(int i=0;i<c.getColumnCount();i++) {
                    digest.update((byte)c.getType(i));
                    if(!c.isNull(i)) digest.update(c.getType(i)==Cursor.FIELD_TYPE_BLOB?c.getBlob(i):c.getString(i).getBytes("UTF-8"));
                }
            }
        }
        StringBuilder result=new StringBuilder();
        for(byte b:digest.digest()) result.append(String.format(Locale.ROOT,"%02x",b&255));
        return result.toString();
    }
    private void project(JSONObject o,Bundle status,int trials) throws Exception {
        Fixture fixture=new Fixture(UUID.randomUUID().toString());
        ScopeDirectories dirs=fixture.open();
        IdentityEvidence a=fact(o,1,2),b=fact(o,2,2);
        List<IdentityEvidence> facts=Arrays.asList(a,b);
        String before;
        try(ScopedDatabase helper=new ScopedDatabase(dirs,3); AndroidScopedStore store=new AndroidScopedStore(dirs,queue)) {
            SQLiteDatabase db=helper.getWritableDatabase();
            for(IdentityEvidence f:facts) db.execSQL("INSERT INTO source(source_key,kind,enabled,generation,manifest_version,status) VALUES(?,'extension',1,1,'1','ok')",
                new Object[]{f.listing.source});
            UUID op=id(40);
            IdentityWriter writer=store.identity();
            long start=System.nanoTime();
            StoreResult<IdentityWriter.Publication> first=ok(writer.apply(op,facts,Collections.emptyList(),0));
            status.putLong("firstUs"+a.medium,(System.nanoTime()-start)/1000);
            check(first.value.roots.get(b.edition).equals(a.edition),"root");
            check(ok(writer.apply(op,facts,Collections.emptyList(),0)).value.replay,"replay");
            db.execSQL("INSERT INTO library_fact VALUES(1,1,x'03',0,x'01','none',x'00')");
            db.execSQL("INSERT INTO library_fact VALUES(2,2,x'02',1,x'04','none',x'00')");
            db.execSQL("INSERT INTO preferred_source_v3 VALUES(2,0,2,2,x'01')");
            db.execSQL("INSERT INTO reader_progress VALUES(2,3,3,x'0100ff',x'02',1)");
            db.execSQL("INSERT INTO bookmark VALUES(randomblob(16),2,3,x'ff00',x'09',0)");
            db.execSQL("INSERT INTO content_unit VALUES(1,randomblob(16),3,3,'owner',x'01',NULL,NULL,'Ready','r')");
            before=hash(db);
            status.putString("before"+a.medium,before);
            CatalogReader reader=store.catalog();
            CatalogReader.Query chapters=query(CatalogReader.View.CHAPTERS,b);
            CatalogReader.Page page=ok(reader.page(chapters,null,1)).value;
            check(page.rows.size()==1 && page.rows.get(0).original.equals(id(201)),"chapter");
            check(ok(reader.page(chapters,page.next,1)).value.rows.get(0).original.equals(id(202)),"seek");
            for(IdentityEvidence f:facts) {
                CatalogReader.Page found=ok(reader.page(query(CatalogReader.View.PREFIX,f),null,40)).value;
                check(found.rows.size()==1 && found.rows.get(0).root.equals(a.work),"listing");
            }
            for(int i=0;i<trials;i++) {
                long rev=1+i*2;
                IdentityCorrection deny=new IdentityCorrection(id(500+i*2),a.edition,b.edition,IdentityCorrection.Action.DENY,
                    rev,id(80),i==0?Collections.emptyList():Collections.singleton(id(499+i*2)));
                List<IdentityCorrection> changes=Collections.singletonList(deny);
                if(trials>1) {
                    db.execSQL("CREATE TRIGGER qa_abort BEFORE INSERT ON applied_command BEGIN SELECT RAISE(ABORT,'cut'); END");
                    check(writer.apply(id(1000+i),facts,changes,rev).get().code==StoreResult.Code.NEEDS_ACTION,"abort");
                    db.execSQL("DROP TRIGGER qa_abort");
                    check(number(db,"SELECT count(DISTINCT root_i) FROM edition_root")==1 && before.equals(hash(db)),"rollback");
                }
                ok(writer.apply(id(1000+i),facts,changes,rev));
                check(number(db,"SELECT count(*) FROM library_card")==2 && before.equals(hash(db)),"split");
                CatalogReader.Page resumed=ok(reader.page(chapters,page.next,1)).value;
                check(resumed.rows.size()==1 && resumed.rows.get(0).original.equals(id(202)) &&
                    resumed.rows.get(0).root.equals(id(202)) && resumed.next.revision==rev+1,"split anchor");
                IdentityCorrection undo=new IdentityCorrection(id(501+i*2),a.edition,b.edition,IdentityCorrection.Action.UNDO,
                    rev+1,id(80),Collections.singleton(deny.id));
                ok(writer.apply(id(2000+i),facts,Collections.singletonList(undo),rev+1));
                check(number(db,"SELECT count(*) FROM library_card WHERE category=1 AND is_favorite=1")==1,"independent registers");
                check(before.equals(hash(db)),"undo");
            }
            db.execSQL("UPDATE source SET enabled=0 WHERE source_i=2");
            check(reader.page(chapters,null,1).get().code==StoreResult.Code.DENIED,"withdrawal");
        }
        ScopeDirectories reopened=fixture.open(); try(ScopedDatabase helper=new ScopedDatabase(reopened,3); AndroidScopedStore again=new AndroidScopedStore(reopened,queue)) {
            SQLiteDatabase db=helper.getWritableDatabase();
            check(before.equals(hash(db)) && number(db,"SELECT count(DISTINCT root_i) FROM edition_root")==1,"restart");
            status.putString("after"+a.medium,hash(db));
            db.execSQL("UPDATE source SET enabled=1 WHERE source_i=2");
            IdentityCorrection negative=new IdentityCorrection(id(9000),a.edition,b.edition,
                IdentityCorrection.Action.DENY,2L*trials+1,id(80),Collections.singleton(id(499+2*trials)));
            ok(again.identity().apply(id(9001),facts,Collections.singletonList(negative),2L*trials+1));
        }
        try(AndroidScopedStore restarted=new AndroidScopedStore(fixture.open(),queue)) {
            IdentityWriter.Publication result=ok(restarted.identity().apply(id(9002),facts,
                Collections.emptyList(),2L*trials+2)).value;
            check(b.edition.equals(result.roots.get(b.edition)) &&
                result.reasons.containsValue(IdentityResolver.Reason.DENIED),"negative after restart");
        }
    }
    private void incremental(JSONObject o,Bundle status) throws Exception {
        Fixture fixture=new Fixture(UUID.randomUUID().toString());
        IdentityEvidence a=fact(o,1,2),b=fact(o,2,2);
        ScopeDirectories dirs=fixture.open();
        try(ScopedDatabase helper=new ScopedDatabase(dirs,3); AndroidScopedStore store=new AndroidScopedStore(dirs,queue)) {
            SQLiteDatabase db=helper.getWritableDatabase();
            for(IdentityEvidence f:Arrays.asList(a,b))
                db.execSQL("INSERT INTO source(source_key,kind,enabled,generation,manifest_version,status) VALUES(?,'extension',1,1,'1','ok')",
                    new Object[]{f.listing.source});
            ok(store.identity().apply(id(40),Collections.singletonList(a),Collections.emptyList(),0));
            check(ok(store.catalog().page(query(CatalogReader.View.PREFIX,a),null,40)).value.rows.size()==1,"singleton");
        }
        try(AndroidScopedStore store=new AndroidScopedStore(fixture.open(),queue)) {
            IdentityWriter.Publication joined=ok(store.identity().apply(id(41),Collections.singletonList(b),Collections.emptyList(),1)).value;
            check(a.edition.equals(joined.roots.get(b.edition)),"persisted candidate");
            for(IdentityEvidence f:Arrays.asList(a,b)) {
                CatalogReader.Page found=ok(store.catalog().page(query(CatalogReader.View.PREFIX,f),null,40)).value;
                check(found.rows.size()==1 && found.rows.get(0).root.equals(a.work),"joined singleton");
            }
            status.putString("incremental"+a.medium,"ok");
        }
        // A complete staged input over the change cap must survive a repeat
        // without claiming a receipt. The existing two-edition graph stays visible.
        List<IdentityEvidence> oversized=Arrays.asList(fact(o,1,100),fact(o,2,100));
        IdentityCorrection deny=new IdentityCorrection(id(500),id(1),id(2),IdentityCorrection.Action.DENY,1,id(80),Collections.emptyList());
        // Avoid the append shortcut by changing the active component and inventory together.
        for(int attempt=0;attempt<2;attempt++) {
            ScopeDirectories scope=fixture.open();
            try(ScopedDatabase helper=new ScopedDatabase(scope,3); AndroidScopedStore store=new AndroidScopedStore(scope,queue)) {
                SQLiteDatabase db=helper.getWritableDatabase();
                IdentityWriter.Publication staged=ok(store.identity().apply(id(44),oversized,Collections.singletonList(deny),2)).value;
                check(staged.pending && number(db,"SELECT count(*) FROM applied_command")==2 &&
                    number(db,"SELECT count(DISTINCT root_i) FROM edition_root")==1,"safe pending");
                if(attempt==1) {
                    db.execSQL("UPDATE source SET enabled=0 WHERE source_i=2");
                    StoreResult<IdentityWriter.Publication> denied=store.identity().apply(id(45),Arrays.asList(a,b),
                        Collections.singletonList(deny),2).get();
                    check(denied.code==StoreResult.Code.DENIED && number(db,"SELECT count(*) FROM applied_command")==2,"revoked pending");
                    db.execSQL("UPDATE source SET enabled=1 WHERE source_i=2");
                    ok(store.identity().apply(id(46),Arrays.asList(a,b),Collections.singletonList(deny),2));
                    check(number(db,"SELECT count(*) FROM db_meta WHERE key='identity.pending'")==0,"superseded");
                    status.putString("pendingReplay"+a.medium,"ok");
                }
            }
        }
    }
    void run(String suite,Bundle status) throws Exception {
        try {
            if(suite.startsWith("interrupt:")) { interrupt(suite.split(":"),status); return; }
            if(suite.startsWith("viewport:")) {
                String[] parts=suite.split(":");
                try(AndroidScopedStore store=new AndroidScopedStore(new Fixture(UUID.fromString(parts[1]).toString()).open(),queue)) {
                    viewport(store);
                    status.putLong("viewportKiB"+parts[2],Debug.getPss());
                }
                return;
            }
            if(suite.equals("Perf03")) { perf(status); return; }
            if(suite.equals("Identity")) identity(status);
            for(String file:new String[]{"comics.json","novels.json"}) {
                JSONObject o=new JSONObject(asset(file));
                if(suite.equals("Chapter")) chapterCases(o);
                else if(suite.equals("Identity")) {
                    incremental(o,status);
                    check(IdentityResolver.resolve(Arrays.asList(fact(o,1,1),fact(o,2,1)),Collections.emptyList(),1)
                        .roots.get(id(2)).equals(id(1)),"dual");
                } else project(o,status,suite.equals("Cuts")?20:1);
            }
        } finally { queue.close(); }
    }
    private void interrupt(String[] args,Bundle status) throws Exception {
        long start=System.nanoTime();
        Fixture fixture=new Fixture(UUID.fromString(args[1]).toString());
        JSONObject o=new JSONObject(asset("comics.json"));
        ScopeDirectories dirs=fixture.open();
        List<IdentityEvidence> pair=Arrays.asList(fact(o,1,2),fact(o,2,2));
        try(ScopedDatabase helper=new ScopedDatabase(dirs,3); AndroidScopedStore store=new AndroidScopedStore(dirs,queue)) {
            SQLiteDatabase db=helper.getWritableDatabase();
            boolean activate=args[2].equals("activate");
            if(args[2].equals("prepare") || activate) {
                for(IdentityEvidence f:pair)
                    db.execSQL("INSERT INTO source(source_key,kind,enabled,generation,manifest_version,status) VALUES(?,'extension',1,1,'1','ok')",
                        new Object[]{f.listing.source});
                ok(store.identity().apply(id(40),pair,Collections.emptyList(),0));
                db.execSQL("INSERT INTO reader_progress VALUES(2,3,3,x'0100ff',x'02',1)");
            } else {
                check(number(db,"SELECT count(*) FROM reader_progress WHERE edition_i=2 AND chapter_i=3 AND origin_i=3 AND locator=x'0100ff'")==1,"progress");
                check(number(db,"SELECT count(DISTINCT root_i) FROM edition_root")==1,"safe root");
                check(number(db,"SELECT count(*) FROM applied_command")==1,"no torn receipt");
            }
            IdentityCorrection deny=new IdentityCorrection(id(500),id(1),id(2),IdentityCorrection.Action.DENY,1,id(80),Collections.emptyList());
            if(activate) {
                // Debug-only observer. Stretch the receipt insert in this isolated fixture
                // and terminate only after observing the live writer in that exact frame.
                db.execSQL("CREATE TRIGGER qa_hold BEFORE INSERT ON applied_command BEGIN SELECT "+
                    "(WITH RECURSIVE n(i) AS (VALUES(1) UNION ALL SELECT i+1 FROM n WHERE i<10000000) SELECT sum(i) FROM n); END");
                Future<?> applying=store.identity().apply(id(1001),pair,Collections.singletonList(deny),1);
                long until=System.nanoTime()+15000000000L;
                while(!applying.isDone() && System.nanoTime()<until) {
                    for(StackTraceElement[] frames:Thread.getAllStackTraces().values())
                        for(StackTraceElement frame:frames)
                            if(frame.getClassName().equals("org.mantra.reader.storage.ReceiptTable") &&
                                frame.getMethodName().equals("insert")) {
                                android.os.Process.killProcess(android.os.Process.myPid());
                                throw new AssertionError("kill returned");
                            }
                    Thread.sleep(5);
                }
                throw new AssertionError("receipt frame not observed");
            }
            if(args[2].equals("resumeActivation")) {
                check(number(db,"SELECT count(*) FROM sqlite_master WHERE name='qa_hold'")==1,"activation fixture");
                db.execSQL("DROP TRIGGER qa_hold");
            } else if(!args[2].equals("recover")) {
                fixture.interruptStage=true;
                store.identity().apply(id(1000),Arrays.asList(fact(o,1,10),fact(o,2,10)),Collections.singletonList(deny),1).get();
                throw new AssertionError("missing cut");
            }
            if(args[2].equals("recover"))
                check(number(db,"SELECT count(*) FROM db_meta WHERE key='identity.pending'")==1,"pending");
            status.putLong("recoverUs",(System.nanoTime()-start)/1000);
            // The interrupted inventory is superseded by a fresh, smaller complete snapshot.
            ok(store.identity().apply(id(1001),pair,Collections.singletonList(deny),1));
            IdentityCorrection undo=new IdentityCorrection(id(501),id(1),id(2),IdentityCorrection.Action.UNDO,2,id(80),Collections.singleton(id(500)));
            ok(store.identity().apply(id(2000),pair,Collections.singletonList(undo),2));
            check(number(db,"SELECT count(DISTINCT root_i) FROM edition_root")==1,"undo");
            check(number(db,"SELECT count(*) FROM reader_progress WHERE edition_i=2 AND chapter_i=3 AND origin_i=3 AND locator=x'0100ff'")==1,"retained");
        }
    }
    private void measureStage(SQLiteDatabase db,AndroidScopedStore store,Bundle status) throws Exception {
        JSONObject o=new JSONObject(asset("comics.json"));
        for(int i=0;i<2;i++) db.execSQL("INSERT INTO source(source_key,kind,enabled,generation,manifest_version,status) VALUES(?,'extension',1,1,'1','ok')",
            new Object[]{o.getJSONArray("sources").getString(i)});
        long revision=0;
        int published=0;
        for(int n:new int[]{9,10,20,50,99,100}) {
            List<IdentityEvidence> facts=Arrays.asList(fact(o,1,n),fact(o,2,n));
            long start=System.nanoTime();
            StoreResult<IdentityWriter.Publication> result=store.identity().apply(id(3000+n),facts,Collections.emptyList(),revision).get();
            long us=(System.nanoTime()-start)/1000;
            boolean held=result.code==StoreResult.Code.RETRYABLE && "pending-budget".equals(result.reason)
                || result.code==StoreResult.Code.OK && result.value.pending;
            status.putString("stage"+n,result.code+" "+result.reason+" pending="+held+" totalUs="+us+" transactionUs="+store.identity().lastActivationNanos()/1000);
            if(!held) {
                check(result.code==StoreResult.Code.OK,"stage "+n+" "+result.reason);
                revision++;
                published=n;
            }
            check(number(db,"SELECT count(*) FROM applied_command")==revision,"stage receipt");
            check(number(db,"SELECT count(*) FROM db_meta WHERE key='identity.pending'")== (held?1:0),"pending");
        }
        status.putInt("splitSize",published);
        if(published==0) return;
        List<IdentityEvidence> pair=Arrays.asList(fact(o,1,published),fact(o,2,published));
        IdentityCorrection deny=new IdentityCorrection(id(4010),id(1),id(2),IdentityCorrection.Action.DENY,1,id(80),Collections.emptyList());
        IdentityCorrection undo=new IdentityCorrection(id(4011),id(1),id(2),IdentityCorrection.Action.UNDO,2,id(80),Collections.singleton(deny.id));
        for(IdentityCorrection correction:Arrays.asList(deny,undo)) {
            boolean split=correction==deny;
            StoreResult<IdentityWriter.Publication> r=store.identity().apply(id(split?4020:4021),pair,
                Collections.singletonList(correction),revision).get();
            boolean held=r.code==StoreResult.Code.RETRYABLE && "pending-budget".equals(r.reason) ||
                r.code==StoreResult.Code.OK && r.value.pending;
            status.putString(split?"stageSplit":"stageUndo",r.code+" pending="+held+
                " transactionUs="+store.identity().lastActivationNanos()/1000);
            check(held || r.code==StoreResult.Code.OK,"correction "+r.reason);
            if(!held) revision++;
            check(number(db,"SELECT count(*) FROM applied_command")==revision,"correction receipt");
            check(number(db,"SELECT count(*) FROM db_meta WHERE key='identity.pending'")== (held?1:0),"correction pending");
            check(number(db,"SELECT count(DISTINCT active_edition_i) FROM listing WHERE catalog_scope='public' AND source_i IN "+
                "(SELECT source_i FROM source WHERE kind='extension')")== (split!=held?2:1),"correction roots");
            if(held) break;
        }
    }
    private static void populate(SQLiteDatabase db,int works) {
        db.beginTransaction();
        try {
            db.execSQL("CREATE TEMP TABLE series(i INTEGER PRIMARY KEY)");
            db.execSQL("WITH RECURSIVE n(i) AS (VALUES(1) UNION ALL SELECT i+1 FROM n WHERE i<"+(12*works)+") INSERT INTO series SELECT i FROM n");
            db.execSQL("INSERT INTO source VALUES(1,'fixture','official',1,1,'1','ok')");
            db.execSQL("INSERT INTO work SELECT i,randomblob(16),1+i%2,1 FROM series WHERE i<="+works);
            db.execSQL("INSERT INTO edition SELECT work_i,randomblob(16),work_i,'en','main',x'01' FROM work");
            db.execSQL("INSERT INTO library_fact SELECT work_i,1+work_i%5,x'01',work_i%3=0,x'01','none',x'01' FROM work");
            db.execSQL("INSERT INTO library_card SELECT work_i,1+work_i%2,category,is_favorite,CAST(printf('%06d',work_i) AS BLOB) FROM library_fact");
            db.execSQL("INSERT INTO listing SELECT i,1,'public',CAST(i AS BLOB),1+(i-1)%"+works+",1+(i-1)%"+works+",'1','ok' FROM series WHERE i<="+(works*18/10));
            db.execSQL("INSERT INTO title_posting SELECT 1+listing_i%2,CAST('雪title'||listing_i AS BLOB),listing_i,1,1 FROM listing");
            db.execSQL("INSERT INTO chapter SELECT i,randomblob(16),CASE WHEN i<="+works+" THEN 1 ELSE 2+(i-1)%"+(works-1)+" END,'','main',i,'',x'00','1' FROM series");
            db.execSQL("INSERT INTO chapter_card SELECT edition_i,chapter_i,0,1,0,chapter_i,0,'Chapter '||chapter_i FROM chapter");
            db.execSQL("INSERT INTO reader_progress VALUES(1,1,NULL,x'01',x'01',1)");
            db.execSQL("DROP TABLE series");
            db.setTransactionSuccessful();
        } finally { db.endTransaction(); }
    }

    private void perf(Bundle status) throws Exception {
        for(int n:new int[]{1000,10000,50000}) {
            String token=UUID.randomUUID().toString();
            Fixture fixture=new Fixture(token);
            status.putString("fixture"+n,token);
            ScopeDirectories dirs=fixture.open();
            try(ScopedDatabase helper=new ScopedDatabase(dirs,3); AndroidScopedStore store=new AndroidScopedStore(dirs,queue)) {
                SQLiteDatabase db=helper.getWritableDatabase();
                populate(db,Math.min(n,10000));
                db.beginTransaction();
                try {
                    if(n==50000) {
                        db.execSQL("WITH RECURSIVE n(i) AS (VALUES(10001) UNION ALL SELECT i+1 FROM n WHERE i<50000) INSERT INTO work SELECT i,randomblob(16),1+i%2,1 FROM n");
                        db.execSQL("INSERT INTO edition SELECT work_i,randomblob(16),work_i,'en','main',x'01' FROM work WHERE work_i>10000");
                        db.execSQL("INSERT INTO listing SELECT work_i+8000,1,'public',CAST(work_i+8000 AS BLOB),work_i,work_i,'1','ok' FROM work WHERE work_i>10000");
                        db.execSQL("INSERT INTO title_posting SELECT 1+listing_i%2,CAST('雪title'||listing_i AS BLOB),listing_i,1,1 FROM listing WHERE listing_i>18000");
                        check(number(db,"SELECT count(*) FROM work LEFT JOIN library_fact USING(work_i) WHERE library_fact.work_i IS NULL")==40000,"eviction");
                    }
                    db.execSQL("INSERT INTO work_root SELECT work_i,work_i,1 FROM work");
                    db.execSQL("INSERT INTO edition_root SELECT edition_i,edition_i,1 FROM edition");
                    db.execSQL("UPDATE edition SET uuid=x'00000000000040008000000000010001' WHERE edition_i=1");
                    db.execSQL("UPDATE listing SET visibility='PUBLIC'");
                    db.execSQL("INSERT INTO identity_evidence SELECT listing_i,listing_i,'edition','test',x'01','1',0,9223372036854775807,'PUBLIC','public' FROM listing");
                    db.execSQL("INSERT INTO metadata_field SELECT listing_i,'title','und',term,listing_i FROM title_posting");
                    db.execSQL("INSERT INTO listing_chapter SELECT chapter_i,1,CAST(chapter_i AS BLOB),chapter_i,chapter_i,chapter_i,label,'1','unknown' FROM chapter_card WHERE edition_i=1");
                    db.setTransactionSuccessful();
                } finally { db.endTransaction(); }
                for(String sql:new String[]{"SELECT * FROM library_card WHERE media=1 AND category=1 ORDER BY sort_key,work_i LIMIT 40",
                    "SELECT * FROM chapter_card WHERE edition_i=1 ORDER BY volume_sort,known_sort,ordinal_sort,lane_sort,part_sort,chapter_i LIMIT 40",
                    "SELECT * FROM title_posting WHERE media=1 AND term>=x'01' AND term<x'ff' ORDER BY term,listing_i,alias_index LIMIT 40"}) {
                    try(Cursor c=db.rawQuery("EXPLAIN QUERY PLAN "+sql,null)) {
                        check(c.moveToFirst(),"plan");
                        status.putString("plan"+n+"_"+sql.split(" ")[3],c.getString(3));
                        check(c.getString(3).contains("INDEX"),"scan");
                    }
                }
                CatalogReader reader=store.catalog();
                for(int k=0;k<5;k++) {
                    CatalogReader.View view=new CatalogReader.View[]{CatalogReader.View.LIBRARY,CatalogReader.View.CHAPTERS,
                        CatalogReader.View.LIBRARY,CatalogReader.View.PREFIX,CatalogReader.View.FAVORITES}[k];
                    CatalogReader.Query q=new CatalogReader.Query(view,k==1?NOVELS:COMICS,1,id(65537),"雪title","fixture","public",1,1);
                    long[] samples=new long[100];
                    ProjectionCursor cursor=null;
                    for(int i=0;i<105;i++) {
                        long start=System.nanoTime();
                        CatalogReader.Page page=ok(reader.page(q,cursor,40)).value;
                        long us=(System.nanoTime()-start)/1000;
                        check(page.rows.size()==40,"page "+n+" "+k+" "+i);
                        if(k==2) cursor=(i+1)%(n==1000?2:20)==0?null:page.next;
                        if(i>=5) samples[i-5]=us;
                    }
                    status.putString("samples"+n+"_"+k,Arrays.toString(samples));
                    Arrays.sort(samples);
                    status.putLong("p95us"+n+"_"+k,samples[94]);
                }
                if(n==10000) measureStage(db,store,status);
                status.putLong("bytes"+n,number(db,"PRAGMA page_count")*number(db,"PRAGMA page_size"));
            }
            if(n==10000) {
                long[] cold=new long[100];
                for(int i=0;i<100;i++) {
                    long start=System.nanoTime();
                    try(AndroidScopedStore store=new AndroidScopedStore(fixture.open(),queue)) {
                        viewport(store);
                        cold[i]=(System.nanoTime()-start)/1000;
                    }
                }
                status.putString("opens",Arrays.toString(cold));
                Arrays.sort(cold);
                status.putLong("open95us",cold[94]);
            }
        }
    }
    private static void viewport(AndroidScopedStore store) throws Exception {
        CatalogReader.Query q=new CatalogReader.Query(CatalogReader.View.LIBRARY,COMICS,1,null,"","","",0,1);
        check(ok(store.catalog().page(q,null,40)).value.rows.size()==40,"viewport");
    }
}



