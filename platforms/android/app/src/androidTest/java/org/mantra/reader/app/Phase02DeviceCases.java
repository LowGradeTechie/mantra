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
import org.mantra.reader.storage.*;
import static org.mantra.domain.data.ScopeCapability.Kind.*;
import static org.mantra.domain.data.StoreResult.Code.*;

final class Phase02DeviceCases {
    private final Instrumentation runner;
    private final ScopeAuthority authority = new ScopeAuthority();
    private final StoreDispatcher queue = new StoreDispatcher();
    private final ScopeCapability ordinary = authority.issue(ORDINARY), hidden = authority.issue(PRIVATE);

    Phase02DeviceCases(Instrumentation runner) { this.runner=runner; }
    private static void check(boolean ok,String name) { if (!ok) throw new AssertionError(name); }

    private final class Fixture extends ContextWrapper implements ScopeDirectories.Registry {
        final File folder;
        String publicationCut, cleanupCut;
        Fixture(String id) {
            super(runner.getTargetContext());
            folder = new File(super.getNoBackupFilesDir(),"qa-"+id);
            if (!folder.isDirectory()) check(folder.mkdir(),"fixture");
        }
        @Override public Context getApplicationContext() { return this; }
        @Override public File getNoBackupFilesDir() {
            // Marker only in the fixture context. After rename, directory sync resolves the
            // root before the DB reference. Revoke next resolves it during file cleanup.
            if (cleanupCut!=null) pause(cleanupCut);
            if (publicationCut!=null) {
                for (String profile:new String[]{"profile-01","profile-02"}) {
                    File[] staged=new File(folder,profile).listFiles((dir,name)->name.endsWith(".sealed"));
                    if (staged!=null && staged.length!=0) pause(publicationCut);
                }
            }
            return folder;
        }
        public boolean registered(ScopeAuthority a) { return a==authority; }
    }
    private String asset(String name) throws Exception {
        try (Scanner input=new Scanner(runner.getContext().getAssets().open("phase02/"+name),"UTF-8")) {
            return input.useDelimiter("\\A").next();
        }
    }
    private static long number(SQLiteDatabase db,String query) {
        return DatabaseUtils.longForQuery(db,query,null);
    }
    private static void integrity(SQLiteDatabase db) {
        check(number(db,"PRAGMA foreign_keys")==1,"fk");
        db.beginTransactionNonExclusive();
        try { check(number(db,"PRAGMA synchronous")>=2,"writer sync"); }
        finally { db.endTransaction(); }
        check("ok".equals(DatabaseUtils.stringForQuery(db,"PRAGMA quick_check",null)),"integrity");
        try (Cursor c=db.rawQuery("PRAGMA foreign_key_check",null)) { check(!c.moveToFirst(),"relationships"); }
    }

    private File seed(ScopeDirectories dirs,int version) throws Exception {
        try (ScopedDatabase helper=new ScopedDatabase(dirs,version)) {
            SQLiteDatabase db=helper.getWritableDatabase();
            db.beginTransaction();
            try {
                for (int i=1;i<=version;i++)
                    for (String q:asset("seed_v"+i+".sql").split(";")) if (!q.trim().isEmpty()) db.execSQL(q);
                db.setTransactionSuccessful();
            } finally { db.endTransaction(); }
            integrity(db);
            return new File(db.getPath());
        }
    }
    private static String hex(byte[] bytes) {
        StringBuilder result=new StringBuilder();
        for (byte b:bytes) result.append("0123456789ABCDEF".charAt((b&255)>>4)).append("0123456789ABCDEF".charAt(b&15));
        return result.toString();
    }
    private void facts(SQLiteDatabase db,int version) throws Exception {
        integrity(db);
        check(db.getVersion()==3,"version");
        check(number(db,"SELECT count(*) FROM db_meta WHERE key='repair.manifest.v2'")==
            (version==1 ? 1 : 0),"repair cursor");
        JSONObject golden=new JSONObject(asset("expected_facts.json"));
        Iterator<String> keys=golden.keys();
        while (keys.hasNext()) {
            String table=keys.next();
            JSONArray rows=version==0 || (version==1 && table.equals("content_manifest")) ?
                new JSONArray() : golden.getJSONArray(table);
            String filter=table.equals("applied_command") ? " WHERE op_uuid=zeroblob(16)" : "";
            try (Cursor c=db.rawQuery("SELECT * FROM "+table+filter+" ORDER BY 1",null)) {
                check(c.getCount()==rows.length(),table);
                while (c.moveToNext()) {
                    JSONArray row=rows.getJSONArray(c.getPosition());
                    check(row.length()==c.getColumnCount(),table);
                    for (int i=0;i<row.length();i++) {
                        String actual=c.getType(i)==Cursor.FIELD_TYPE_BLOB ? hex(c.getBlob(i)) : c.getString(i);
                        check(row.isNull(i) ? actual==null : row.getString(i).equals(actual),table+"."+c.getColumnName(i));
                    }
                }
            }
        }
        check(number(db,"SELECT count(*) FROM active_read_v3")==0,"active span");
    }
    private void upgrade(Bundle status) throws Exception {
        for (ScopeCapability cap:new ScopeCapability[]{ordinary,hidden}) {
            for (int v=0;v<=2;v++) {
                ScopeDirectories dirs=new ScopeDirectories(new Fixture(UUID.randomUUID().toString()),authority,cap);
                if (v>0) seed(dirs,v);
                for (int pass=0;pass<2;pass++) {
                    try (ScopedDatabase helper=new ScopedDatabase(dirs,3)) {
                        SQLiteDatabase db=helper.getWritableDatabase();
                        facts(db,v);
                        status.putString("journal",DatabaseUtils.stringForQuery(db,"PRAGMA journal_mode",null));
                        if (cap==ordinary) check(number(db,"SELECT count(*) FROM sync_op")==0,"sync");
                    }
                }
            }
            for (String fault:new String[]{"origin","listing","workRoot","editionRoot","chapterRoot","cycle","fk","newer","corrupt","hole","full"}) {
                ScopeDirectories dirs=new ScopeDirectories(new Fixture(UUID.randomUUID().toString()),authority,cap);
                File path=seed(dirs,1);
                try (SQLiteDatabase db=SQLiteDatabase.openDatabase(path.getPath(),null,0)) {
                    if (fault.equals("origin")) db.execSQL("UPDATE reader_progress SET origin_i=2 WHERE edition_i=1");
                    if (fault.equals("listing")) db.execSQL("UPDATE listing_chapter SET listing_i=2,stable_key=x'02' WHERE listing_chapter_i=1");
                    if (fault.equals("workRoot")) {
                        db.execSQL("INSERT INTO work_root VALUES(1,2,1)");
                        db.execSQL("UPDATE read_preference SET edition_i=2,listing_i=2 WHERE work_i=1");
                    }
                    if (fault.equals("editionRoot")) {
                        db.execSQL("INSERT INTO edition_root VALUES(2,1,1)");
                        db.execSQL("UPDATE listing SET active_edition_i=2 WHERE listing_i=1");
                    }
                    if (fault.equals("chapterRoot")) db.execSQL("INSERT INTO chapter_root VALUES(2,1,1)");
                    if (fault.equals("cycle")) db.execSQL("INSERT INTO work_root VALUES(1,2,1),(2,1,1)");
                    if (fault.equals("fk")) db.execSQL("UPDATE bookmark SET chapter_i=42");
                    if (fault.equals("newer")) db.setVersion(4);
                    if (fault.equals("hole")) db.execSQL("DROP INDEX chapter_seek");
                }
                if (fault.equals("corrupt")) {
                    try (RandomAccessFile file=new RandomAccessFile(path,"rw")) { file.writeLong(0); }
                }
                long size=path.length();
                try (ScopedDatabase helper=new ScopedDatabase(dirs,3) {
                    @Override public void onUpgrade(SQLiteDatabase db,int before,int after) {
                        if (fault.equals("full")) {
                            long pages=number(db,"PRAGMA page_count");
                            check(number(db,"PRAGMA max_page_count="+pages)==pages,"writer page limit");
                        }
                        super.onUpgrade(db,before,after);
                    }
                }) {
                    helper.getWritableDatabase();
                    throw new AssertionError(fault);
                } catch (SQLiteException expected) { check(path.length()==size,fault+" preserved"); }
                if (!fault.equals("corrupt")) try (SQLiteDatabase db=SQLiteDatabase.openDatabase(path.getPath(),null,SQLiteDatabase.OPEN_READONLY)) {
                    check(db.getVersion()==(fault.equals("newer") ? 4 : 1),fault+" rollback");
                    check(number(db,"SELECT count(*) FROM applied_command")==1,"receipt");
                }
            }
        }
        status.putInt("upgrades",6);
    }
    private static File envelope(File folder,String profile) {
        File[] files=new File(folder,profile).listFiles((dir,name)->name.endsWith(".sealed"));
        check(files!=null && files.length==1,"envelope");
        return files[0];
    }
    private static void swap(File a,File b) {
        File temp=new File(a.getParentFile(),"swap");
        check(a.renameTo(temp) && b.renameTo(a) && temp.renameTo(b),"swap");
    }
    private void scope(Bundle status) throws Exception {
        Fixture f=new Fixture(UUID.randomUUID().toString());
        ScopeDirectories normal=new ScopeDirectories(f,authority,ordinary);
        ScopeDirectories other=new ScopeDirectories(f,authority,hidden);
        try (AndroidScopedStore a=new AndroidScopedStore(normal,queue);
             AndroidScopedStore b=new AndroidScopedStore(other,queue)) {
            for (PreferenceKey key:new PreferenceKey[]{PreferenceKey.COMICS,PreferenceKey.NOVELS}) {
                UUID id=UUID.randomUUID();
                PreferenceStore p=a.preferences();
                Future<StoreResult<CommandReceipt>> x=p.set(key,"reading",id,0), y=p.set(key,"reading",id,0);
                check(x.get().code==OK && y.get().code==OK && x.get().value.committedMillis==y.get().value.committedMillis,"retry");
                check(p.set(key,"completed",id,0).get().code==INVALID,"digest");
                check(p.set(key,"completed",UUID.randomUUID(),0).get().code==CONFLICT,"stamp");
                check(b.preferences().set(key,"dropped",id,0).get().code==OK,"private");
                check(!ExportEligibility.preference(authority,ordinary,b.preferences().read(key).get(),key),"export");
                check(p.read(key).get().revision==1 && "reading".equals(p.read(key).get().value),"ordinary");
            }
            ScopeCapability temp=authority.issue(EPHEMERAL);
            String[] before=f.folder.list();
            try (ScopedMemoryStore memory=new ScopedMemoryStore(authority,temp,queue)) {
                check(memory.set(PreferenceKey.MEDIA,"novels",UUID.randomUUID(),0).get().code==OK,"memory");
                try { new ScopeDirectories(f,authority,temp); throw new AssertionError(); }
                catch (SecurityException expected) { check(Arrays.equals(before,f.folder.list()),"disk"); }
            }
            UUID account=UUID.randomUUID();
            AndroidCredentialVault.Binding binding=new AndroidCredentialVault.Binding("src","licensed",account,1);
            check(a.vault().put(binding,new byte[]{1}).get().code==OK,"publish");
            check(b.vault().use(binding,v->{}).get().code==DENIED,"private grant");
            check(b.vault().put(binding,new byte[]{2}).get().code==OK,"private publish");
            File first=envelope(f.folder,"profile-01"), second=envelope(f.folder,"profile-02");
            swap(first,second);
            check(a.vault().use(binding,v->{throw new AssertionError();}).get().code==NEEDS_ACTION,"swap");
            swap(first,second);
            check(a.vault().use(binding,v->check(v[0]==1,"secret")).get().code==OK,"read");
            java.security.KeyStore ks=java.security.KeyStore.getInstance("AndroidKeyStore");
            ks.load(null);
            String alias="mantra.v1.profile-01."+first.getName().replace(".sealed","");
            javax.crypto.SecretKey key=(javax.crypto.SecretKey)ks.getKey(alias,null);
            android.security.keystore.KeyInfo info=(android.security.keystore.KeyInfo)
                javax.crypto.SecretKeyFactory.getInstance("AES","AndroidKeyStore")
                    .getKeySpec(key,android.security.keystore.KeyInfo.class);
            status.putBoolean("hardware",info.isInsideSecureHardware());
            ks.deleteEntry(alias);
            check(a.vault().use(binding,v->{}).get().code==NEEDS_ACTION,"key loss");
            check(a.preferences().read(PreferenceKey.COMICS).get().code==OK,"local");
            check(b.vault().revoke(binding).get().code==OK,"revoke");
            check(b.vault().use(binding,v->{}).get().code==DENIED,"replay");
            check(b.vault().put(binding,new byte[]{4}).get().code==DENIED,"old epoch");
            AndroidCredentialVault.Binding renewed=new AndroidCredentialVault.Binding("src","licensed",account,2);
            check(b.vault().put(renewed,new byte[]{3}).get().code==OK,"renew");
            check(b.vault().use(binding,v->{}).get().code==DENIED,"stale generation");
            check(b.vault().revoke(renewed).get().code==OK,"renew cleanup");
            authority.revoke(hidden);
            check(b.preferences().read(PreferenceKey.COMICS).get().code==DENIED,"stale");
            check(!authority.deliver(hidden,1,1,()->{throw new AssertionError();}),"late");
            check(a.preferences().read(PreferenceKey.COMICS).get().code==OK,"independent");
        }
    }


    private void cut(String[] spec,Bundle status) throws Exception {
        String boundary=spec[1];
        String token=UUID.fromString(spec[2]).toString();
        int version=Integer.parseInt(spec[3]);
        ScopeCapability cap=spec[4].equals("ordinary") ? ordinary : hidden;
        Fixture f=new Fixture(token);
        ScopeDirectories dirs=new ScopeDirectories(f,authority,cap);
        boolean prepare=spec[0].equals("arm");
        File dbFile=new File(new File(f.folder,cap==ordinary ? "profile-01" : "profile-02"),"facts.sqlite");
        if (prepare) {
            check(!dbFile.exists(),"fresh cut");
            seed(dirs,version);
        } else {
            check(dbFile.isFile(),"missing fixture");
            try (SQLiteDatabase old=SQLiteDatabase.openDatabase(dbFile.getPath(),null,SQLiteDatabase.OPEN_READONLY)) {
                check(old.getVersion()==(boundary.equals("migration") ? version : 3),"durable version");
            }
        }
        long start=SystemClock.elapsedRealtime();
        try (ScopedDatabase helper=new ScopedDatabase(dirs,3) {
            @Override public void onUpgrade(SQLiteDatabase db,int old,int target) {
                super.onUpgrade(db,old,target);
                if (prepare && boundary.equals("migration")) pause(token);
            }
        }) {
            SQLiteDatabase db=helper.getWritableDatabase();
            if (prepare && boundary.equals("opened")) pause(token);
            facts(db,version);
            if (prepare && boundary.startsWith("write")) {
                db.beginTransactionNonExclusive();
                try {
                    db.execSQL("INSERT INTO preference VALUES('ui.media',CAST('novels' AS BLOB),x'0000000000000001')");
                    UUID id=UUID.fromString(token);
                    byte[] uuid=java.nio.ByteBuffer.allocate(16).putLong(id.getMostSignificantBits())
                        .putLong(id.getLeastSignificantBits()).array();
                    db.execSQL("INSERT INTO applied_command VALUES(?,?,'ok',10)",
                        new Object[]{uuid,CommandReceipt.digest(PreferenceKey.MEDIA,"novels",0)});
                    if (boundary.equals("writeBefore")) pause(token);
                    db.setTransactionSuccessful();
                } finally { db.endTransaction(); }
                pause(token);
            }
            if (!prepare) {
                check(number(db,"SELECT count(*) FROM preference")==
                    (boundary.equals("writeAfter") ? 1 : 0),"effect");
                check(number(db,"SELECT count(*) FROM applied_command")==
                    (boundary.equals("writeAfter") ? 2 : 1),"receipt");
                status.putLong("reopenMs",SystemClock.elapsedRealtime()-start);
            }
        }
        AndroidCredentialVault.Binding grant=new AndroidCredentialVault.Binding("fixture","licensed",UUID.fromString(token),1);
        if (!prepare && boundary.equals("writeAfter")) {
            try (AndroidScopedStore store=new AndroidScopedStore(dirs,queue)) {
                UUID id=UUID.fromString(token);
                PreferenceStore prefs=store.preferences();
                StoreResult<CommandReceipt> ack=prefs.set(PreferenceKey.MEDIA,"novels",id,0).get();
                check(ack.code==OK && id.equals(ack.value.id) && ack.value.committedMillis==10,"exact receipt");
                StoreResult<String> read=prefs.read(PreferenceKey.MEDIA).get();
                check(read.code==OK && read.revision==1 && "novels".equals(read.value),"exact payload");
            }
        }
        if (boundary.startsWith("vault")) {
            try (AndroidScopedStore store=new AndroidScopedStore(dirs,queue)) {
                if (prepare) {
                    if (boundary.equals("vaultStaged")) f.publicationCut=token;
                    check(store.vault().put(grant,new byte[]{7}).get().code==OK,"put");
                    if (boundary.equals("vaultFenced")) f.cleanupCut=token;
                    if (boundary.equals("vaultRevoke") || boundary.equals("vaultFenced"))
                        check(store.vault().revoke(grant).get().code==OK,"revoke");
                    pause(token);
                }
                check(store.vault().use(grant,v->check(v[0]==7,"vault")).get().code==
                    (boundary.equals("vaultPublish") ? OK : DENIED),"authority");
                if (boundary.equals("vaultStaged"))
                    check(store.vault().put(grant,new byte[]{7}).get().code==OK,"staged cleanup");
                check(store.vault().revoke(grant).get().code==OK,"cleanup");
            }
        }
        if (prepare) throw new AssertionError("missing cut");
    }
    private static void pause(String token) {
        android.util.Log.i("MantraCut",token);
        SystemClock.sleep(90000);
        throw new AssertionError("cut timeout");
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

    private static void page(SQLiteDatabase db,String sql) {
        try (Cursor c=db.rawQuery(sql,null)) {
            check(c.getCount()==40,"viewport");
            while (c.moveToNext()) c.getLong(0);
        }
    }

    private void perf(Bundle status) throws Exception {
        for (int n:new int[]{1000,10000}) {
            String fixture=UUID.randomUUID().toString();
            status.putString("fixture"+n,fixture);
            Fixture f=new Fixture(fixture);
            ScopeDirectories dirs=new ScopeDirectories(f,authority,ordinary);
            String library="SELECT work_i,sort_key FROM library_card WHERE media=1 AND category=1 ";
            String order=" ORDER BY sort_key,work_i LIMIT 40";
            String chapters="SELECT chapter_i,label FROM chapter_card WHERE edition_i=1 ORDER BY volume_sort,known_sort,ordinal_sort,lane_sort,part_sort,chapter_i LIMIT 40";
            String[] sql={library+order,chapters,library+"AND sort_key>CAST('000400' AS BLOB)"+order};
            try (ScopedDatabase helper=new ScopedDatabase(dirs,3)) {
                SQLiteDatabase db=helper.getWritableDatabase();
                populate(db,n);
                for (int i=0;i<3;i++) {
                    try (Cursor c=db.rawQuery("EXPLAIN QUERY PLAN "+sql[i],null)) {
                        check(c.moveToFirst(),"plan");
                        status.putString("plan"+n+"_"+i,c.getString(3));
                        do { check(!c.getString(3).contains("TEMP B-TREE"),"sort"); } while(c.moveToNext());
                    }
                }
                for (int k=0;k<5;k++) {
                    long[] samples=new long[100];
                    for (int j=0;j<105;j++) {
                        long start=System.nanoTime();
                        if (k<3) page(db,k==2 && n==10000 ? library+"AND sort_key>CAST(printf('%06d',"+(j%20*400)+") AS BLOB)"+order : sql[k]);
                        else {
                            db.beginTransactionNonExclusive();
                            try {
                                if (k==3) {
                                    db.execSQL("UPDATE library_fact SET is_favorite=1-is_favorite,favorite_stamp=randomblob(8) WHERE work_i=1");
                                    db.execSQL("UPDATE library_card SET is_favorite=1-is_favorite WHERE work_i=1");
                                } else db.execSQL("UPDATE reader_progress SET locator=randomblob(32),stamp=randomblob(8) WHERE edition_i=1");
                                db.execSQL("INSERT INTO applied_command VALUES(randomblob(16),randomblob(32),'ok',1)");
                                db.setTransactionSuccessful();
                            } finally { db.endTransaction(); }
                        }
                        if (j>=5) samples[j-5]=(System.nanoTime()-start)/1000;
                    }
                    status.putString("us"+n+"_"+k,Arrays.toString(samples));
                    Arrays.sort(samples);
                    status.putLong("p95us"+n+"_"+k,samples[94]);
                }
                status.putLong("pssKiB"+n,Debug.getPss());
            }
            long[] opens=new long[100];
            for (int j=0;j<100;j++) {
                long start=System.nanoTime();
                try (ScopedDatabase helper=new ScopedDatabase(dirs,3)) {
                    page(helper.getWritableDatabase(),sql[0]);
                    opens[j]=(System.nanoTime()-start)/1000;
                }
            }
            status.putString("openUs"+n,Arrays.toString(opens));
            Arrays.sort(opens);
            status.putLong("open95us"+n,opens[94]);
            long size=0;
            for (File file:new File(f.folder,"profile-01").listFiles()) size+=file.length();
            status.putLong("bytes"+n,size);
        }
    }

    private void viewport(String[] args,Bundle status) throws Exception {
        String token=UUID.fromString(args[1]).toString();
        int n=Integer.parseInt(args[2]);
        Fixture fixture=new Fixture(token);
        check(new File(fixture.folder,"profile-01/facts.sqlite").isFile(),"viewport fixture");
        ScopeDirectories dirs=new ScopeDirectories(fixture,authority,ordinary);
        try (ScopedDatabase helper=new ScopedDatabase(dirs,3)) {
            SQLiteDatabase db=helper.getWritableDatabase();
            String query="SELECT work_i,sort_key FROM library_card WHERE media=1 AND category=1 ORDER BY sort_key,work_i LIMIT 40";
            for (int i=0;i<5;i++) page(db,query);
            status.putInt("pid",android.os.Process.myPid());
            status.putLong("viewportKiB"+n,Debug.getPss());
            check(number(db,"SELECT count(*) FROM work")==n,"fixture size");
        }
    }

    void run(String suite,Bundle status) throws Exception {
        try {
            if (suite.startsWith("viewport:")) {
                viewport(suite.split(":"),status);
                return;
            }
            if (suite.startsWith("arm:") || suite.startsWith("resume:")) {
                cut(suite.split(":"),status);
                return;
            }
            switch (suite) {
                case "Perf03": perf(status); break;
                case "Upgrade": upgrade(status); break;
                case "Scope": scope(status); break;
                default: throw new IllegalArgumentException(suite);
            }
        } finally { queue.close(); }
    }
}
