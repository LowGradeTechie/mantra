package org.mantra.reader.storage;

import android.content.res.AssetManager;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.*;
import java.io.*;
import java.util.*;

final class MigrationChain {
    private final AssetManager assets;
    private final boolean ordinary;
    MigrationChain(AssetManager assets,boolean ordinary) { this.assets = assets; this.ordinary = ordinary; }

    static List<String> steps(int old,int target,boolean ordinary) {
        if (old < 0 || old >= target || target > 3) throw new IllegalArgumentException();
        List<String> result = new ArrayList<>();
        if (old == 0) {
            result.add("core_v1_shared");
            if (ordinary) result.add("core_v1_ordinary");
        }
        if (old < 2 && target >= 2) result.add("media_v2_shared");
        if (target == 3) {
            result.add("tracking_sync_v3_shared");
            if (ordinary) result.add("tracking_sync_v3_ordinary");
            result.add("choices_v3_backfill");
        }
        return result;
    }

    private String asset(String name) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(assets.open("db/"+name),"UTF-8"))) {
            StringBuilder sql = new StringBuilder();
            for (String line; (line=in.readLine()) != null;) sql.append(line).append((char)10);
            return sql.toString();
        } catch (IOException e) { throw new SQLiteException("Migration unavailable"); }
    }

    void checkSchema(SQLiteDatabase db,int version) {
        String expected = asset((ordinary ? "ordinary" : "private")+version+".schema");
        StringBuilder actual = new StringBuilder();
        try (Cursor c = db.rawQuery("SELECT sql FROM sqlite_master WHERE type IN ('table','index') "+
                "AND name!='android_metadata' AND name NOT LIKE 'sqlite_%' ORDER BY name",null)) {
            while (c.moveToNext()) {
                String statement=c.getString(0);
                for (int i=0;i<statement.length();i++) {
                    char ch=statement.charAt(i);
                    if (ch>' ') actual.append(ch);
                }
                actual.append((char)10);
            }
        }
        if (!expected.contentEquals(actual)) throw new SQLiteException("Schema mismatch v"+version);
    }


    private static void reject(SQLiteDatabase db,String sql) {
        try (Cursor c = db.rawQuery(sql,null)) {
            if (c.moveToFirst()) throw new SQLiteException("Relationship "+c.getLong(0));
        }
    }
    private static void relationships(SQLiteDatabase db) {
        // A component points directly at its representative. Reject chains and cycles
        // before using a single join to resolve any legacy identity.
        for (String kind : new String[]{"work","edition","chapter"}) {
            reject(db,"SELECT a."+kind+"_i FROM "+kind+"_root a JOIN "+kind+"_root b "+
                "ON b."+kind+"_i=a.root_i WHERE b.root_i<>a.root_i LIMIT 1");
        }
        reject(db,"SELECT r.work_i FROM work_root r JOIN work a USING(work_i) "+
            "JOIN work b ON b.work_i=r.root_i WHERE a.media<>b.media LIMIT 1");
        reject(db,"SELECT r.edition_i FROM edition_root r JOIN edition a USING(edition_i) "+
            "JOIN edition b ON b.edition_i=r.root_i "+
            "LEFT JOIN work_root x ON x.work_i=a.work_i LEFT JOIN work_root y ON y.work_i=b.work_i "+
            "WHERE COALESCE(x.root_i,a.work_i)<>COALESCE(y.root_i,b.work_i) LIMIT 1");
        reject(db,"SELECT r.chapter_i FROM chapter_root r JOIN chapter a USING(chapter_i) "+
            "JOIN chapter b ON b.chapter_i=r.root_i "+
            "LEFT JOIN edition_root x ON x.edition_i=a.edition_i LEFT JOIN edition_root y ON y.edition_i=b.edition_i "+
            "WHERE COALESCE(x.root_i,a.edition_i)<>COALESCE(y.root_i,b.edition_i) LIMIT 1");
        reject(db,"SELECT lc.listing_chapter_i FROM listing_chapter lc JOIN listing l USING(listing_i) "+
            "JOIN chapter c ON c.chapter_i=lc.active_chapter_i "+
            "LEFT JOIN edition_root x ON x.edition_i=c.edition_i "+
            "LEFT JOIN edition_root y ON y.edition_i=l.active_edition_i "+
            "WHERE COALESCE(x.root_i,c.edition_i)<>COALESCE(y.root_i,l.active_edition_i) LIMIT 1");
        reject(db,"SELECT p.work_i FROM read_preference p JOIN listing l USING(listing_i) "+
            "JOIN edition e ON e.edition_i=p.edition_i "+
            "LEFT JOIN edition_root a ON a.edition_i=p.edition_i "+
            "LEFT JOIN edition_root b ON b.edition_i=l.active_edition_i "+
            "LEFT JOIN work_root w ON w.work_i=p.work_i LEFT JOIN work_root r ON r.work_i=e.work_i "+
            "WHERE COALESCE(w.root_i,p.work_i)<>COALESCE(r.root_i,e.work_i) OR "+
            "COALESCE(a.root_i,p.edition_i)<>COALESCE(b.root_i,l.active_edition_i) LIMIT 1");
        for (String table : new String[]{"bookmark","reader_progress"}) {
            reject(db,"SELECT p.chapter_i FROM "+table+" p JOIN chapter c USING(chapter_i) "+
                "LEFT JOIN edition_root a ON a.edition_i=p.edition_i "+
                "LEFT JOIN edition_root b ON b.edition_i=c.edition_i "+
                "WHERE COALESCE(a.root_i,p.edition_i)<>COALESCE(b.root_i,c.edition_i) LIMIT 1");
        }
        for (String table : new String[]{"reader_progress","content_unit"}) {
            reject(db,"SELECT p.chapter_i FROM "+table+" p JOIN listing_chapter l ON l.listing_chapter_i=p.origin_i "+
                "LEFT JOIN chapter_root a ON a.chapter_i=p.chapter_i "+
                "LEFT JOIN chapter_root b ON b.chapter_i=l.active_chapter_i "+
                "WHERE COALESCE(a.root_i,p.chapter_i)<>COALESCE(b.root_i,l.active_chapter_i) LIMIT 1");
        }
    }

    void apply(SQLiteDatabase db,int old,int target) {
        if (!db.inTransaction()) throw new SQLiteException("Missing transaction");
        if (old > 0) checkSchema(db,old);
        for (String step : steps(old,target,ordinary)) {
            if (step.equals("choices_v3_backfill")) relationships(db);
            for (String sql : asset(step+".sql").split(";")) if (!sql.trim().isEmpty()) db.execSQL(sql);
        }
        if (old == 1 && target >= 2) {
            db.execSQL("INSERT INTO db_meta(key,value) SELECT 'repair.manifest.v2',zeroblob(8) "+
                "WHERE EXISTS(SELECT 1 FROM content_unit WHERE state='Ready')");
        }
        checkSchema(db,target);
        try (Cursor fk = db.rawQuery("PRAGMA foreign_key_check",null)) {
            if (fk.moveToFirst()) throw new SQLiteException("Foreign key "+fk.getLong(1));
        }
        if (!"ok".equals(DatabaseUtils.stringForQuery(db,"PRAGMA quick_check",null)))
            throw new SQLiteException("Integrity");
    }
}
