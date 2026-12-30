package org.mantra.domain.data;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public final class CommandReceipt {
    public final UUID id;
    public final long committedMillis;
    public CommandReceipt(UUID id, long time) { this.id = id; committedMillis = time; }

    public static byte[] digest(PreferenceKey key, String value, long expected) {
        if (!key.accepts(value) || expected < 0) throw new IllegalArgumentException();
        try {
            MessageDigest hash = MessageDigest.getInstance("SHA-256");
            for (String field : new String[]{"preference.set", key.key, value}) {
                byte[] bytes = field.getBytes(StandardCharsets.UTF_8);
                hash.update(ByteBuffer.allocate(4).putInt(bytes.length).array());
                hash.update(bytes);
            }
            return hash.digest(ByteBuffer.allocate(8).putLong(expected).array());
        } catch (NoSuchAlgorithmException impossible) { throw new AssertionError(impossible); }
    }
}
