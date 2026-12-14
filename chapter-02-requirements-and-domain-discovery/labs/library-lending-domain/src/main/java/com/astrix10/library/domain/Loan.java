package com.astrix10.library.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/** A borrowing relationship with an explicit identity and lifecycle. */
public final class Loan {
    private final UUID id;
    private final UUID memberId;
    private final UUID copyId;
    private final Instant borrowedAt;
    private final Instant dueAt;
    private Instant returnedAt;

    /** Creates an active loan whose due instant must follow its start instant. */
    public Loan(UUID id, UUID memberId, UUID copyId, Instant borrowedAt, Instant dueAt) {
        this.id = Objects.requireNonNull(id, "id");
        this.memberId = Objects.requireNonNull(memberId, "memberId");
        this.copyId = Objects.requireNonNull(copyId, "copyId");
        this.borrowedAt = Objects.requireNonNull(borrowedAt, "borrowedAt");
        this.dueAt = Objects.requireNonNull(dueAt, "dueAt");
        if (!dueAt.isAfter(borrowedAt)) throw new IllegalArgumentException("dueAt must be after borrowedAt");
    }

    /** Marks this loan returned; duplicate returns are rejected. */
    public void markReturned(Instant returnedAt) {
        Objects.requireNonNull(returnedAt, "returnedAt");
        if (this.returnedAt != null) throw new DomainException("Loan has already been returned");
        if (returnedAt.isBefore(borrowedAt)) throw new IllegalArgumentException("returnedAt cannot precede borrowedAt");
        this.returnedAt = returnedAt;
    }

    /** Returns the loan identity. */
    public UUID id() { return id; }
    /** Returns the borrowing member identity. */
    public UUID memberId() { return memberId; }
    /** Returns the borrowed physical copy identity. */
    public UUID copyId() { return copyId; }
    /** Returns the loan start instant. */
    public Instant borrowedAt() { return borrowedAt; }
    /** Returns the due instant. */
    public Instant dueAt() { return dueAt; }
    /** Returns the return instant, or null while active. */
    public Instant returnedAt() { return returnedAt; }
    /** Indicates whether this loan has not yet been returned. */
    public boolean isActive() { return returnedAt == null; }
    /** Indicates whether an active loan is past due at the supplied instant. */
    public boolean isOverdueAt(Instant instant) {
        return isActive() && Objects.requireNonNull(instant, "instant").isAfter(dueAt);
    }
}