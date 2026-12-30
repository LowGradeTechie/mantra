package org.mantra.reader.storage;

import android.content.Context;
import java.io.File;
import org.mantra.domain.data.*;

public final class ScopeDirectories {
    public interface Registry { boolean registered(ScopeAuthority authority); }
    final ScopeAuthority authority;
    final ScopeCapability cap;
    final Context context;
    final String profile;

    public ScopeDirectories(Context context, ScopeAuthority authority, ScopeCapability cap) {
        this.context = context.getApplicationContext();
        if (!((Registry)this.context).registered(authority) || !authority.live(cap) ||
                cap.kind == ScopeCapability.Kind.EPHEMERAL) throw new SecurityException();
        this.authority = authority;
        this.cap = cap;
        profile = cap.kind == ScopeCapability.Kind.ORDINARY ? "profile-01" : "profile-02";
    }
    File root() {
        if (!authority.live(cap)) throw new SecurityException();
        File dir = new File(context.getNoBackupFilesDir(),profile);
        if (!dir.isDirectory() && !dir.mkdir() && !dir.isDirectory()) throw new IllegalStateException();
        return dir;
    }
    File database() { return new File(root(),"facts.sqlite"); }
    File envelope(java.util.UUID id) { return new File(root(),id+".sealed"); }
}
