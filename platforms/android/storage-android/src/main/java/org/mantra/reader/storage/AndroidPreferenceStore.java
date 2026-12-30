package org.mantra.reader.storage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.Future;
import org.mantra.domain.data.*;

final class AndroidPreferenceStore implements PreferenceStore {
    private final AndroidScopedStore owner;
    AndroidPreferenceStore(AndroidScopedStore owner) { this.owner = owner; }

    private StoreResult<String> current(SQLiteDatabase db, PreferenceKey key) {
        if (key == null) return StoreResult.error(owner.scope(),StoreResult.Code.INVALID,"key",0);
        try (Cursor c = db.rawQuery("SELECT value,stamp FROM preference WHERE key=?",new String[]{key.key})) {
            if (!c.moveToFirst()) return StoreResult.ok(owner.scope(),null,0);
            String value = new String(c.getBlob(0),StandardCharsets.UTF_8);
            byte[] stamp = c.getBlob(1);
            if (!key.accepts(value) || stamp.length != 8 || ByteBuffer.wrap(stamp).getLong() <= 0)
                return StoreResult.error(owner.scope(),StoreResult.Code.NEEDS_ACTION,"preference",0);
            return StoreResult.ok(owner.scope(),value,ByteBuffer.wrap(stamp).getLong());
        }
    }

    public Future<StoreResult<String>> read(PreferenceKey key) {
        return owner.dispatch(false, db -> current(db,key));
    }
    public Future<StoreResult<CommandReceipt>> set(PreferenceKey key,String value,UUID id,long expected) {
        return owner.dispatch(true, db -> {
            ScopeCapability cap = owner.scope();
            if (key == null || !key.accepts(value) || id == null || expected < 0 || expected == Long.MAX_VALUE)
                return StoreResult.error(cap,StoreResult.Code.INVALID,"preference",0);
            byte[] digest = CommandReceipt.digest(key,value,expected);
            StoreResult<CommandReceipt> prior = ReceiptTable.lookup(db,cap,id,digest);
            if (prior != null) return prior;
            StoreResult<String> old = current(db,key);
            if (old.code != StoreResult.Code.OK) return StoreResult.error(cap,old.code,old.reason,0);
            if (expected != old.revision) return StoreResult.error(cap,StoreResult.Code.CONFLICT,key.key,old.revision);
            if (!value.equals(old.value)) {
                db.execSQL(expected == 0 ? "INSERT INTO preference(value,stamp,key) VALUES(?,?,?)" :
                    "UPDATE preference SET value=?,stamp=? WHERE key=?",new Object[]{
                    value.getBytes(StandardCharsets.UTF_8),ByteBuffer.allocate(8).putLong(expected+1).array(),key.key});
            }
            return StoreResult.ok(cap,ReceiptTable.insert(db,id,digest),0);
        });
    }
}
