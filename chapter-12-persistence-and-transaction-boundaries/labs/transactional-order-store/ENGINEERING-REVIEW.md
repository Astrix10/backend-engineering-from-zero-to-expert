# Engineering Review — Transactional Order Store

## Transaction contract
A unit of work groups writes so commit makes the intended change visible and rollback discards staged changes. Specify isolation, read-your-writes behavior, duplicate writes, commit failure, and retry semantics.

## Lifecycle
```mermaid
stateDiagram-v2
    [*] --> ACTIVE
    ACTIVE --> COMMITTED: commit succeeds
    ACTIVE --> ROLLED_BACK: rollback
    ACTIVE --> FAILED: commit fails
    COMMITTED --> [*]
    ROLLED_BACK --> [*]
    FAILED --> [*]
```

## Test matrix
Commit, rollback, empty transaction, repeated commit, rollback after commit, commit failure, concurrent readers, lost update, and atomic visibility of multiple writes.

## Senior-level review
An in-memory snapshot is educational, not a database transaction. Production persistence needs ACID transaction boundaries, isolation-level awareness, optimistic/pessimistic locking, constraint enforcement, connection lifecycle management, and clear transaction propagation. Do not hold database transactions open across remote network calls.

## Interview extensions
Explain READ COMMITTED vs REPEATABLE READ vs SERIALIZABLE; solve lost updates; design an outbox; discuss transaction retries and idempotency.
