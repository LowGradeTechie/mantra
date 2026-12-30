package org.mantra.reader.storage;

import java.util.*;
import java.util.concurrent.Future;
import org.mantra.domain.data.*;

public final class ScopedMemoryStore implements ScopedStore, PreferenceStore, AutoCloseable {
    private final ScopeAuthority root;
    private final ScopeCapability cap;
    private final StoreDispatcher queue;
    private final Map<PreferenceKey,StoreResult<String>> values = new EnumMap<>(PreferenceKey.class);
    private final Map<UUID,byte[]> hashes = new HashMap<>();
    private final Map<UUID,CommandReceipt> receipts = new HashMap<>();

    public ScopedMemoryStore(ScopeAuthority root, ScopeCapability cap, StoreDispatcher queue) {
        if (!root.live(cap) || cap.kind != ScopeCapability.Kind.EPHEMERAL) throw new SecurityException();
        this.root = root;
        this.cap = cap;
        this.queue = queue;
    }
    public ScopeCapability scope() { return cap; }
    public PreferenceStore preferences() { return this; }
    public Future<StoreResult<String>> read(PreferenceKey key) {
        return queue.submit(cap,false,false,() -> root.fenced(cap,() ->
            key == null ? StoreResult.error(cap,StoreResult.Code.INVALID,"key",0) :
            values.containsKey(key) ? values.get(key) : StoreResult.ok(cap,null,0)));
    }
    public Future<StoreResult<CommandReceipt>> set(PreferenceKey key,String value,UUID id,long expected) {
        return queue.submit(cap,true,false,() -> root.fenced(cap,() -> {
            if (key == null || !key.accepts(value) || id == null || expected < 0)
                return StoreResult.error(cap,StoreResult.Code.INVALID,"value",0);
            byte[] digest = CommandReceipt.digest(key,value,expected);
            if (hashes.containsKey(id)) return Arrays.equals(hashes.get(id),digest) ?
                StoreResult.ok(cap,receipts.get(id),0) : StoreResult.error(cap,StoreResult.Code.INVALID,"command",0);
            StoreResult<String> old = values.get(key);
            long revision = old == null ? 0 : old.revision;
            if (revision != expected) return StoreResult.error(cap,StoreResult.Code.CONFLICT,key.key,revision);
            if (receipts.size() >= 512) return StoreResult.error(cap,StoreResult.Code.NEEDS_ACTION,"capacity",0);
            if (old == null || !value.equals(old.value)) values.put(key,StoreResult.ok(cap,value,revision+1));
            hashes.put(id,digest);
            receipts.put(id,new CommandReceipt(id,System.currentTimeMillis()));
            return StoreResult.ok(cap,receipts.get(id),0);
        }));
    }
    public void close() {
        root.revoke(cap);
        values.clear();
        hashes.clear();
        receipts.clear();
    }
}
