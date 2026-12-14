package com.astrix10.chapter23;
import java.math.BigDecimal; import java.util.*;
/** Payment aggregate enforcing authorization, capture, void and refund transitions. */
public final class Payment {
 public enum Status { CREATED, AUTHORIZED, CAPTURED, VOIDED, REFUNDED }
 private final UUID id; private final BigDecimal amount; private Status status=Status.CREATED;
 public Payment(UUID id,BigDecimal amount){this.id=Objects.requireNonNull(id);this.amount=Objects.requireNonNull(amount);if(amount.signum()<=0)throw new IllegalArgumentException("amount must be positive");}
 /** Records successful authorization. */ public void authorize(){transition(Status.CREATED,Status.AUTHORIZED);}
 /** Captures an authorized payment. */ public void capture(){transition(Status.AUTHORIZED,Status.CAPTURED);}
 /** Voids an authorization that has not been captured. */ public void voidAuthorization(){transition(Status.AUTHORIZED,Status.VOIDED);}
 /** Refunds a captured payment in this simplified full-refund model. */ public void refund(){transition(Status.CAPTURED,Status.REFUNDED);}
 private void transition(Status expected,Status next){if(status!=expected)throw new IllegalStateException("Expected "+expected+" but was "+status);status=next;}
 public UUID id(){return id;} public BigDecimal amount(){return amount;} public Status status(){return status;}
}