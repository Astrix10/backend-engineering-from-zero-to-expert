# Engineering Review — Reservation Lifecycle

## State model
States: REQUESTED, CONFIRMED, CANCELLED, EXPIRED. Define allowed transitions explicitly; terminal states must not be reopened accidentally. Repeated confirmation/cancellation behavior must be a deliberate API contract rather than an incidental exception.

## State transition diagram
```mermaid
stateDiagram-v2
    [*] --> REQUESTED
    REQUESTED --> CONFIRMED: confirm
    REQUESTED --> CANCELLED: cancel
    REQUESTED --> EXPIRED: expire
    CONFIRMED --> CANCELLED: cancel (policy permitting)
    CONFIRMED --> [*]
    CANCELLED --> [*]
    EXPIRED --> [*]
```

## Test matrix
Every allowed edge, every forbidden edge, repeated commands, null inputs, concurrent confirm-vs-cancel, and state preservation after rejected transitions.

## Senior-level review
For persisted reservations, use compare-and-set semantics such as UPDATE ... WHERE status = expected AND version = expectedVersion. Check affected-row count to detect a lost race. Emit domain events only after commit (transactional outbox when delivery must be reliable). Define expiration ownership and clock source.

## Interview extensions
Implement a transition table instead of nested conditionals; discuss state pattern vs enum; handle two concurrent commands and idempotent retries.
