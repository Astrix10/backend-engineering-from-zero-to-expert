# Engineering Review — Payment Lifecycle

## Lifecycle and invariants
A payment follows CREATED → AUTHORIZED → CAPTURED → REFUNDED, or AUTHORIZED → VOIDED. Only legal transitions are allowed. Amount and currency are immutable for the payment intent. Refund policy must specify full vs partial refunds and cumulative refund limits.

## State model
```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> AUTHORIZED: authorization accepted
    AUTHORIZED --> CAPTURED: capture accepted
    AUTHORIZED --> VOIDED: void accepted
    CAPTURED --> REFUNDED: full refund accepted
    VOIDED --> [*]
    REFUNDED --> [*]
```

## Test matrix
Every legal/illegal transition, repeated command, provider decline, timeout with unknown outcome, duplicate webhook, partial refund boundary, currency precision, and concurrent capture/void.

## Senior-level review
A local enum is not a payment orchestration system. Use idempotency keys for commands, persist provider references, verify webhook signatures, tolerate out-of-order/duplicate callbacks, and reconcile unknown outcomes. Model authorization/capture/refund as separate attempts with immutable audit records. Never assume timeout means the provider did not process the request.

## Interview extensions
Design partial refunds; handle webhook replay; model payment retries safely; explain authorization vs capture; reconcile provider and internal ledgers.
