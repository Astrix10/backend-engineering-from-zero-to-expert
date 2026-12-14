package com.astrix10.chapter23;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

/**
 * In-memory payment aggregate enforcing legal lifecycle transitions.
 *
 * <p>Synchronization protects one instance in one JVM only. Persistence and
 * optimistic locking are required for multi-process payment orchestration.</p>
 */
public final class Payment {

    public enum Status {
        CREATED, AUTHORIZED, CAPTURED, VOIDED, REFUNDED
    }

    private final UUID id;
    private final BigDecimal amount;
    private Status status = Status.CREATED;

    /**
     * Creates a payment intent with a positive amount.
     *
     * @param id stable payment identifier
     * @param amount immutable payment amount
     */
    public Payment(UUID id, BigDecimal amount) {
        this.id = Objects.requireNonNull(id, "id");
        this.amount = Objects.requireNonNull(amount, "amount");
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
    }

    /** Records successful authorization. */
    public synchronized void authorize() {
        transition(Status.CREATED, Status.AUTHORIZED);
    }

    /** Captures an authorized payment. */
    public synchronized void capture() {
        transition(Status.AUTHORIZED, Status.CAPTURED);
    }

    /** Voids an authorization that has not been captured. */
    public synchronized void voidAuthorization() {
        transition(Status.AUTHORIZED, Status.VOIDED);
    }

    /** Refunds a captured payment in this simplified full-refund model. */
    public synchronized void refund() {
        transition(Status.CAPTURED, Status.REFUNDED);
    }

    private void transition(Status expected, Status next) {
        if (status != expected) {
            throw new IllegalStateException(
                    "Expected " + expected + " but was " + status);
        }
        status = next;
    }

    public UUID id() {
        return id;
    }

    public BigDecimal amount() {
        return amount;
    }

    public synchronized Status status() {
        return status;
    }
}
