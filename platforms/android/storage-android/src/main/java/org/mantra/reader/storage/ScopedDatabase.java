package org.mantra.reader.storage;

import android.database.sqlite.*;
import android.database.DatabaseUtils;
import org.mantra.domain.data.ScopeCapability;

public class ScopedDatabase extends SQLiteOpenHelper {
    private final ScopeDirectories dirs;
    private final MigrationChain chain;

    public ScopedDatabase(ScopeDirectories dirs,int version) {
        super(dirs.context,dirs.database().getAbsolutePath(),null,version,
            database -> { throw new SQLiteDatabaseCorruptException("Recovery required"); });
        if (version < 1 || version > 3) throw new IllegalArgumentException();
        this.dirs = dirs;
        target = version;
        chain = new MigrationChain(dirs.context.getAssets(),dirs.cap.kind == ScopeCapability.Kind.ORDINARY);
        setWriteAheadLoggingEnabled(true);
    }
    @Override public void onConfigure(SQLiteDatabase db) {
        if (!dirs.authority.live(dirs.cap)) throw new SecurityException();
        db.setForeignKeyConstraintsEnabled(true);
        String mode = DatabaseUtils.stringForQuery(db,"PRAGMA journal_mode",null);
        if (!"wal".equalsIgnoreCase(mode) && !"delete".equalsIgnoreCase(mode) &&
            !"truncate".equalsIgnoreCase(mode) && !"persist".equalsIgnoreCase(mode))
            throw new SQLiteException("Unsafe journal");
        db.execSQL("PRAGMA synchronous=FULL");
        if (DatabaseUtils.longForQuery(db,"PRAGMA synchronous",null) < 2 ||
            DatabaseUtils.longForQuery(db,"PRAGMA foreign_keys",null) != 1)
            throw new SQLiteException("Unsafe configuration");
    }
    @Override public void onCreate(SQLiteDatabase db) { onUpgrade(db,0,target); }
    private final int target;
    @Override public void onUpgrade(SQLiteDatabase db,int before,int after) {
        if (!dirs.authority.live(dirs.cap)) throw new SecurityException();
        if (dirs.root().getUsableSpace() < 64L*1024*1024)
            throw new SQLiteFullException("Migration reserve");
        chain.apply(db,before,after);
    }
    @Override public void onOpen(SQLiteDatabase db) {
        if (!dirs.authority.live(dirs.cap)) throw new SecurityException();
        db.beginTransactionNonExclusive();
        try {
            if (DatabaseUtils.longForQuery(db,"PRAGMA synchronous",null)<2)
                throw new SQLiteException("Writer durability");
        } finally { db.endTransaction(); }
        chain.checkSchema(db,db.getVersion());
    }
}
