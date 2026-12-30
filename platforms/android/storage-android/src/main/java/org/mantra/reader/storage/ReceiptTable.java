package org.mantra.reader.storage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.UUID;
import org.mantra.domain.data.*;

final class ReceiptTable {
    static byte[] bytes(UUID id) {
        return ByteBuffer.allocate(16).putLong(id.getMostSignificantBits()).putLong(id.getLeastSignificantBits()).array();
    }

    static StoreResult<CommandReceipt> lookup(SQLiteDatabase db, ScopeCapability cap, UUID id, byte[] digest) {
        // Bind a BLOB on the primary key, keeping the receipt index usable.
        try (Cursor c = db.rawQueryWithFactory((database,driver,table,q) -> {
            q.bindBlob(1,bytes(id));
            return new android.database.sqlite.SQLiteCursor(driver,table,q);
        }, "SELECT request_digest,status,committed_ms FROM applied_command WHERE op_uuid=?", null,null)) {
            if (!c.moveToFirst()) return null;
            if (!MessageDigest.isEqual(c.getBlob(0),digest) || !"ok".equals(c.getString(1)))
                return StoreResult.error(cap,StoreResult.Code.INVALID,"command",0);
            return StoreResult.ok(cap,new CommandReceipt(id,c.getLong(2)),0);
        }
    }
    static CommandReceipt insert(SQLiteDatabase db, UUID id, byte[] digest) {
        CommandReceipt ack = new CommandReceipt(id,System.currentTimeMillis());
        db.execSQL("INSERT INTO applied_command VALUES(?,?,?,?)",
            new Object[]{bytes(id),digest,"ok",ack.committedMillis});
        return ack;
    }
}
