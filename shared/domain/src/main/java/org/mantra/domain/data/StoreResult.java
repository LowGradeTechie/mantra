package org.mantra.domain.data;

public final class StoreResult<T> {
    public enum Code { OK, PARTIAL, CANCELED, DENIED, RETRYABLE, CONFLICT, INVALID, UNSUPPORTED, NEEDS_ACTION }
    public final ScopeCapability scope;
    public final Code code;
    public final T value;
    public final long revision;
    public final String reason;

    private StoreResult(ScopeCapability scope, Code code, T value, long revision, String reason) {
        this.scope = scope;
        this.code = code;
        this.value = value;
        this.revision = revision;
        this.reason = reason;
    }
    public static <T> StoreResult<T> ok(ScopeCapability scope, T value, long revision) {
        return new StoreResult<>(scope, Code.OK, value, revision, null);
    }
    public static <T> StoreResult<T> error(ScopeCapability scope, Code code, String reason, long revision) {
        if (code == Code.OK) throw new IllegalArgumentException();
        return new StoreResult<>(scope, code, null, revision, reason);
    }
}
