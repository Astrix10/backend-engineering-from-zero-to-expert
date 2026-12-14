# Engineering Review — Notification Dispatcher

## Dispatch contract
A notification is routed to a registered channel. The idempotency key must suppress duplicate effects, but the key's scope, retention period, and persistence are part of the contract. Provider failures must not be recorded as successful delivery.

## Interaction
```mermaid
sequenceDiagram
    participant API
    participant D as Dispatcher
    participant I as IdempotencyStore
    participant C as Channel provider
    API->>D: dispatch(key, channel, recipient, message)
    D->>I: claim key
    alt key already completed/in progress
      I-->>D: duplicate
      D-->>API: duplicate result
    else newly claimed
      D->>C: send
      C-->>D: provider result
      D->>I: mark delivered or schedule retry
      D-->>API: dispatch result
    end
```

## Test matrix
Duplicate key, concurrent duplicate requests, unknown channel, provider exception, timeout, transient/permanent failure, invalid recipient, retry after failure, and idempotency-key expiry.

## Senior-level review
An in-memory Set is neither durable nor safe across replicas. Persist notification state and use a transactional outbox to avoid losing events between business commit and dispatch. Model QUEUED, SENDING, SENT, FAILED, and RETRY_SCHEDULED; use provider idempotency where available. Delivery is usually at-least-once, not exactly-once.

## Interview extensions
Design fan-out, retries with backoff, dead-letter handling, user preferences, provider rate limits, and delivery receipts.
