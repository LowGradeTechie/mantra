package org.mantra.domain.data;

public final class ScopeCapability {
    public enum Kind { ORDINARY, PRIVATE, EPHEMERAL }
    public final Kind kind;
    public final long generation;
    ScopeCapability(Kind kind, long generation) {
        this.kind = kind;
        this.generation = generation;
    }
}
