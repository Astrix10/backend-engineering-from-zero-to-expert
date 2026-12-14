package com.astrix10.chapter03;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
/** Models a reservation lifecycle with explicit, guarded state transitions. */
public final class Reservation {
 public enum State { REQUESTED, CONFIRMED, CANCELLED, EXPIRED }
 private final UUID id; private State state; private final Instant createdAt;
 public Reservation(UUID id, Instant createdAt){this.id=Objects.requireNonNull(id);this.createdAt=Objects.requireNonNull(createdAt);this.state=State.REQUESTED;}
 /** Confirms a reservation that is still awaiting confirmation. */
 public void confirm(){transition(State.REQUESTED,State.CONFIRMED);}
 /** Cancels a reservation that has not already been cancelled or expired. */
 public void cancel(){if(state==State.CANCELLED||state==State.EXPIRED)throw new IllegalStateException("Reservation is closed");state=State.CANCELLED;}
 /** Expires a pending request. */
 public void expire(){transition(State.REQUESTED,State.EXPIRED);}
 private void transition(State expected,State target){if(state!=expected)throw new IllegalStateException("Expected "+expected+" but was "+state);state=target;}
 public UUID id(){return id;} public State state(){return state;} public Instant createdAt(){return createdAt;}
}