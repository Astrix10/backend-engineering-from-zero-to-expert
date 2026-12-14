package com.astrix10.chapter09;
import java.time.Instant; import java.util.Objects; import java.util.UUID;
/** Aggregate root protecting subscription activation and cancellation invariants. */
public final class Subscription {
 public enum Status { PENDING, ACTIVE, CANCELLED }
 private final UUID id; private final UUID customerId; private Status status; private final Instant createdAt;
 public Subscription(UUID id,UUID customerId,Instant createdAt){this.id=Objects.requireNonNull(id);this.customerId=Objects.requireNonNull(customerId);this.createdAt=Objects.requireNonNull(createdAt);status=Status.PENDING;}
 /** Activates a pending subscription. */ public void activate(){if(status!=Status.PENDING)throw new IllegalStateException("Only pending subscriptions can activate");status=Status.ACTIVE;}
 /** Cancels an active subscription. */ public void cancel(){if(status!=Status.ACTIVE)throw new IllegalStateException("Only active subscriptions can cancel");status=Status.CANCELLED;}
 public UUID id(){return id;} public UUID customerId(){return customerId;} public Status status(){return status;} public Instant createdAt(){return createdAt;}
}