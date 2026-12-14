package com.astrix10.library.domain;

import java.util.Objects;
import java.util.UUID;

/** A library account that may borrow physical book copies. */
public final class Member {
    private final UUID id;
    private final String displayName;
    private final boolean active;

    /** Creates a member with a stable identity and explicit account status. */
    public Member(UUID id, String displayName, boolean active) {
        this.id = Objects.requireNonNull(id, "id");
        if (displayName == null || displayName.isBlank()) throw new IllegalArgumentException("displayName is required");
        this.displayName = displayName.trim();
        this.active = active;
    }

    /** Returns the member identity. */
    public UUID id() { return id; }
    /** Returns the member's display name. */
    public String displayName() { return displayName; }
    /** Returns whether the account is currently active. */
    public boolean isActive() { return active; }
}