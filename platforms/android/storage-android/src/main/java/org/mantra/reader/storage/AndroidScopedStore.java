package org.mantra.reader.storage;

import android.database.sqlite.SQLiteDatabase;
import org.mantra.domain.identity.*;
import java.util.concurrent.Future;
import org.mantra.domain.data.*;

public final class AndroidScopedStore implements ScopedStore, AutoCloseable {
    private final IdentityWriter identity;
    private final CatalogReader catalog=new CatalogProjectionStore(this);
    public IdentityWriter identity() { return identity; }
    public CatalogReader catalog() { return catalog; }
    private final ScopeAuthority root;
    private final ScopeCapability cap;
    private final StoreDispatcher queue;
    private final ScopedDatabase helper;
    private final SQLiteDatabase db;
    private final AndroidCredentialVault vault;
    public AndroidCredentialVault vault() { return vault; }
    interface VaultOperation<T> { StoreResult<T> run(SQLiteDatabase db) throws Exception; }
    <T> Future<StoreResult<T>> vaultTask(VaultOperation<T> task,Runnable erase) {
        return queue.submit(cap,true,false,() -> {
            try { return root.fenced(cap,() -> task.run(db)); }
            catch (SecurityException denied) { throw denied; }
            catch (Exception error) { return StoreResult.error(cap,StoreResult.Code.NEEDS_ACTION,"reauthorize",0); }
        },erase);
    }
    private final PreferenceStore settings = new AndroidPreferenceStore(this);

    public AndroidScopedStore(ScopeDirectories dirs, StoreDispatcher queue) throws Exception {
        this.queue = queue;
        identity=new IdentityStageStore(this,dirs,queue);
        vault = new AndroidCredentialVault(this,dirs);
        root = dirs.authority;
        cap = dirs.cap;
        helper = new ScopedDatabase(dirs,3);
        db = root.fenced(cap,helper::getWritableDatabase);
    }
    public ScopeCapability scope() { return cap; }
    public PreferenceStore preferences() { return settings; }

    public Future<StoreResult<Boolean>> manifestPresent(long unit) {
        return dispatch(false, database -> {
            try (android.database.Cursor cursor=database.rawQuery(
                    "SELECT m.unit_i FROM content_unit u LEFT JOIN content_manifest m USING(unit_i) "+
                    "WHERE u.unit_i=? AND u.state='Ready'",new String[]{Long.toString(unit)})) {
                if (!cursor.moveToFirst()) return StoreResult.error(cap,StoreResult.Code.INVALID,"unit",0);
                if (cursor.isNull(0)) return StoreResult.error(cap,StoreResult.Code.NEEDS_ACTION,"verify",0);
                return StoreResult.ok(cap,true,0);
            }
        });
    }

    interface Operation<T> { StoreResult<T> run(SQLiteDatabase db); }
    <T> Future<StoreResult<T>> dispatch(boolean write, Operation<T> operation) {
        return dispatch(write,operation,null);
    }
    // Run preflight reads on the serialized lane, outside the live transaction.
    // The coordinating job already occupies a reader slot.
    <T> Future<StoreResult<T>> inspectIdentity(Operation<T> operation) {
        return queue.submit(cap,true,true,() -> root.fenced(cap,() -> operation.run(db)));
    }
    static final class Timing { long start,elapsed; }
    <T> Future<StoreResult<T>> dispatch(boolean write, Operation<T> operation, Timing timing) {
        return queue.submit(cap,write,false,() -> root.fenced(cap,() -> {
            if (!write) return operation.run(db);
            if(timing!=null) timing.start=System.nanoTime();
            db.beginTransactionNonExclusive();
            try {
                StoreResult<T> result = operation.run(db);
                if (result.code == StoreResult.Code.OK) db.setTransactionSuccessful();
                return result;
            } finally {
                db.endTransaction();
                if(timing!=null) timing.elapsed=System.nanoTime()-timing.start;
            }
        }));
    }
    @Override public void close() { root.revoke(cap); helper.close(); }
}

