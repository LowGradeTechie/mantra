package org.mantra.reader.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.security.keystore.*;
import android.system.Os;
import android.system.OsConstants;
import android.util.Base64;
import java.io.*;
import java.security.*;
import java.util.*;
import java.util.concurrent.Future;
import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import org.mantra.domain.data.*;

/** One scoped vault. All reference changes use the store writer. No credential enters SQLite. */
public final class AndroidCredentialVault {
    public static final class Binding {
        private final String source, product;
        private final UUID account;
        private final long generation;
        public Binding(String source,String product,UUID account,long generation) {
            if (source == null || source.isEmpty() || source.length()>256 ||
                product == null || product.isEmpty() || product.length()>256 ||
                account == null || generation < 1) throw new IllegalArgumentException();
            this.source=source; this.product=product; this.account=account; this.generation=generation;
        }
        private byte[] frame(String profile,boolean versioned) throws IOException {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(buffer);
            out.writeInt(1);
            out.writeUTF(profile);
            out.writeUTF(source);
            out.writeUTF(product);
            out.write(ReceiptTable.bytes(account));
            if (versioned) out.writeLong(generation);
            return buffer.toByteArray();
        }
    }

    private final AndroidScopedStore store;
    private final ScopeDirectories dirs;
    AndroidCredentialVault(AndroidScopedStore store,ScopeDirectories dirs) {
        this.store=store;
        this.dirs=dirs;
    }

    private String slot(Binding b) throws Exception {
        return "vault."+Base64.encodeToString(MessageDigest.getInstance("SHA-256")
            .digest(b.frame(dirs.profile,false)),Base64.NO_WRAP|Base64.URL_SAFE);
    }
    private static final class Ref {
        final long generation;
        final UUID id;
        final boolean revoked;
        Ref(long generation,UUID id,boolean revoked) {
            this.generation=generation; this.id=id; this.revoked=revoked;
        }
    }
    private Ref reference(SQLiteDatabase db,String slot) throws IOException {
        try (Cursor c=db.rawQuery("SELECT value FROM db_meta WHERE key=?",new String[]{slot})) {
            if (!c.moveToFirst()) return new Ref(0,null,true);
            DataInputStream in=new DataInputStream(new ByteArrayInputStream(c.getBlob(0)));
            return new Ref(in.readLong(),new UUID(in.readLong(),in.readLong()),in.readBoolean());
        }
    }
    private void publish(SQLiteDatabase db,String slot,Ref before,Ref after) throws Exception {
        ByteArrayOutputStream bytes=new ByteArrayOutputStream();
        DataOutputStream out=new DataOutputStream(bytes);
        out.writeLong(after.generation);
        out.write(ReceiptTable.bytes(after.id));
        out.writeBoolean(after.revoked);
        db.beginTransactionNonExclusive();
        try {
            Ref current=reference(db,slot);
            if (current.generation!=before.generation || !Objects.equals(current.id,before.id) ||
                current.revoked!=before.revoked || !dirs.authority.live(dirs.cap)) throw new SecurityException();
            ContentValues row=new ContentValues();
            row.put("value",bytes.toByteArray());
            if (before.id==null) {
                row.put("key",slot);
                db.insertOrThrow("db_meta",null,row);
            } else if (db.update("db_meta",row,"key=?",new String[]{slot})!=1) throw new SecurityException();
            if (!after.revoked) db.delete("db_meta","key=?",new String[]{slot+".pending"});
            db.setTransactionSuccessful();
        } finally { db.endTransaction(); }
    }

    private String alias(UUID id) { return "mantra.v1."+dirs.profile+"."+id; }
    private static KeyStore keys() throws Exception {
        KeyStore ks=KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        return ks;
    }
    // Persist the candidate identity before allocating a key. It is never a readable grant.
    // A later writer can discard an interrupted stage without scanning other profiles.
    private void recoverStage(SQLiteDatabase db,String slot,Ref current) throws Exception {
        String pending=slot+".pending";
        Ref staged=reference(db,pending);
        if (staged.id==null) return;
        if (!staged.id.equals(current.id)) cleanup(staged.id);
        db.delete("db_meta","key=?",new String[]{pending});
    }

    private void cleanup(UUID id) throws Exception {
        File pending=new File(dirs.root(),id+".pending");
        if (pending.exists() && !pending.delete()) throw new IOException();
        File file=dirs.envelope(id);
        if (file.exists() && !file.delete()) throw new IOException();
        KeyStore ks=keys();
        if (ks.containsAlias(alias(id))) ks.deleteEntry(alias(id));
    }

    /** Takes ownership of the input and erases it even on admission failure. */
    public Future<StoreResult<Boolean>> put(Binding b,byte[] input) {
        if (input.length==0 || input.length>16384) {
            Arrays.fill(input,(byte)0);
            throw new IllegalArgumentException();
        }
        byte[] secret=input.clone();
        Arrays.fill(input,(byte)0);
        return store.vaultTask(db -> {
            String slot=slot(b);
            Ref old=reference(db,slot);
            recoverStage(db,slot,old);
            if (!old.revoked || b.generation<old.generation || b.generation==Long.MAX_VALUE) throw new SecurityException();
            if (old.id!=null) cleanup(old.id);
            UUID id=UUID.randomUUID();
            publish(db,slot+".pending",new Ref(0,null,true),new Ref(b.generation,id,true));
            KeyGenerator generator=KeyGenerator.getInstance("AES","AndroidKeyStore");
            generator.init(new KeyGenParameterSpec.Builder(alias(id),KeyProperties.PURPOSE_ENCRYPT|KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256).build());
            Cipher cipher=Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE,generator.generateKey());
            cipher.updateAAD(b.frame(dirs.profile,true));
            byte[] ciphertext=cipher.doFinal(secret);
            if (cipher.getIV().length!=12) throw new GeneralSecurityException();
            File dest=dirs.envelope(id);
            File temp=new File(dirs.root(),id+".pending");
            try (FileOutputStream out=new FileOutputStream(temp)) {
                out.write(cipher.getIV());
                out.write(ciphertext);
                out.getFD().sync();
            }
            Os.rename(temp.getPath(),dest.getPath());
            FileDescriptor directory=Os.open(dirs.root().getPath(),OsConstants.O_RDONLY,0);
            try { Os.fsync(directory); } finally { Os.close(directory); }
            publish(db,slot,old,new Ref(b.generation,id,false));
            return StoreResult.ok(dirs.cap,true,b.generation);
        },() -> Arrays.fill(secret,(byte)0));
    }

    public interface Consumer { void use(byte[] credential); }
    public Future<StoreResult<Boolean>> use(Binding b,Consumer consumer) {
        return store.vaultTask(db -> {
            Ref ref=reference(db,slot(b));
            if (ref.revoked || ref.generation!=b.generation) throw new SecurityException();
            File file=dirs.envelope(ref.id);
            long size=file.length();
            if (size<29 || size>16412) throw new IOException();
            byte[] bytes=new byte[(int)size];
            try (DataInputStream in=new DataInputStream(new FileInputStream(file))) { in.readFully(bytes); }
            Cipher cipher=Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE,keys().getKey(alias(ref.id),null),new GCMParameterSpec(128,bytes,0,12));
            cipher.updateAAD(b.frame(dirs.profile,true));
            byte[] clear=cipher.doFinal(bytes,12,bytes.length-12);
            try { consumer.use(clear); } finally { Arrays.fill(clear,(byte)0); }
            return StoreResult.ok(dirs.cap,true,b.generation);
        },() -> {});
    }
    public Future<StoreResult<Boolean>> revoke(Binding b) {
        return store.vaultTask(db -> {
            String slot=slot(b);
            Ref old=reference(db,slot);
            recoverStage(db,slot,old);
            if (old.id==null || old.generation!=(old.revoked ? b.generation+1 : b.generation))
                throw new SecurityException();
            if (!old.revoked) publish(db,slot,old,new Ref(old.generation+1,old.id,true));
            cleanup(old.id);
            return StoreResult.ok(dirs.cap,true,b.generation);
        },() -> {});
    }
}
