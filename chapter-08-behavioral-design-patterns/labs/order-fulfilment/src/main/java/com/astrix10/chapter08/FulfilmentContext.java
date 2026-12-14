package com.astrix10.chapter08;
import java.util.Objects;
/** Uses a replaceable fulfilment strategy while enforcing a single terminal transition. */
public final class FulfilmentContext {
 public enum State { CREATED, PACKED, SHIPPED, DELIVERED, CANCELLED }
 public interface Strategy { void fulfil(String orderId); }
 private State state=State.CREATED;
 /** Packs an order that is newly created. */ public void pack(){transition(State.CREATED,State.PACKED);}
 /** Ships a packed order through the supplied strategy. */ public void ship(String orderId,Strategy strategy){if(state!=State.PACKED)throw new IllegalStateException("Order must be packed");Objects.requireNonNull(strategy).fulfil(orderId);state=State.SHIPPED;}
 /** Marks a shipped order delivered. */ public void deliver(){transition(State.SHIPPED,State.DELIVERED);}
 /** Cancels an order before shipment. */ public void cancel(){if(state==State.SHIPPED||state==State.DELIVERED)throw new IllegalStateException("Already shipped");if(state==State.CANCELLED)throw new IllegalStateException("Already cancelled");state=State.CANCELLED;}
 private void transition(State expected,State next){if(state!=expected)throw new IllegalStateException("Expected "+expected+" but was "+state);state=next;}
 public State state(){return state;}
}