# Engineering Review — Order Fulfilment

## Behavioral model
The context coordinates lifecycle state and delegates state-specific behavior. Define legal transitions, duplicate command semantics, and whether commands are synchronous or produce asynchronous work. Domain events must represent committed facts, not intentions.

## State model
```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> PAID: payment accepted
    PAID --> ALLOCATED: inventory reserved
    ALLOCATED --> SHIPPED: carrier accepted
    CREATED --> CANCELLED: cancel
    PAID --> CANCELLED: cancel if policy allows
    ALLOCATED --> CANCELLED: release stock then cancel
    SHIPPED --> [*]
    CANCELLED --> [*]
```

## Test matrix
Every transition, forbidden transition, duplicate command, downstream failure, compensation failure, event ordering, and retry after partial completion.

## Senior-level review
A local state object cannot guarantee cross-service atomicity. Model long-running fulfillment as a saga/process manager with durable state, idempotent handlers, outbox/inbox deduplication, timeout policies, and compensating actions. Persist transition history for auditability.

## Interview extensions
Compare State and Strategy; design a saga; prevent duplicate shipment on message redelivery; explain at-least-once delivery.
