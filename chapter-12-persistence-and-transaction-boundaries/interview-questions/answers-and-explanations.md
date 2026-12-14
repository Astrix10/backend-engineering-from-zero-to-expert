# Chapter 12 — Answers and Explanations

## Beginner

### 1. ACID
Atomicity: all-or-nothing transaction. Consistency: committed state satisfies constraints/invariants. Isolation: concurrent transactions behave according to the chosen isolation semantics. Durability: committed changes survive failures according to database guarantees.

### 2. Transaction boundary
It defines which operations commit or roll back together. Place it around a use case that must preserve a consistency invariant. Avoid transactions that span slow remote calls or unrelated work.

### 3. Flush versus commit
Flush sends pending ORM changes to the database within the current transaction, allowing SQL and constraint errors to surface. Commit makes the transaction durable/visible according to isolation semantics. Flush is not commit; rollback can still undo flushed changes.

### 4. Domain versus ORM
ORM entities carry persistence lifecycle, proxies, lazy loading, and mapping concerns. Coupling them to business logic makes tests and invariants depend on infrastructure. Use domain models or carefully isolated persistence models and explicit mapping where complexity warrants it.

### 5. N+1
One query loads a collection and then one additional query executes for each item. Fix with fetch joins, entity graphs, batch fetching, projections, or query redesign. Avoid blindly eager-loading entire object graphs.

## Intermediate

### 6. Optimistic versus pessimistic locking
Optimistic locking uses a version or conditional update to detect conflicts at write time; good when conflicts are relatively rare. Pessimistic locking acquires database locks to serialize access; useful for hot critical rows but increases blocking and deadlock risk.

### 7. Isolation anomalies
Dirty read observes uncommitted data. Non-repeatable read sees a row change between reads in one transaction. Phantom read sees a changed set of rows matching a predicate. Exact prevention depends on database engine and isolation implementation; serializable provides the strongest standard isolation but may abort transactions.

### 8. Money transfer
Validate positive amount and currency, then in one transaction debit and credit with concurrency control, record transfer/audit state, and enforce sufficient funds atomically. Use consistent lock order or conditional updates. Do not call payment networks inside the DB transaction.

### 9. Spring @Transactional
In typical proxy mode, Spring creates an interceptor around eligible method calls, opening/joining a transaction and committing or rolling back based on configured rules. Self-invocation can bypass the proxy; default rollback behavior historically targets unchecked exceptions and Errors, so configure rollback rules intentionally. Transaction manager and thread-bound context matter.

### 10. Constraints
Concurrent requests can pass application checks simultaneously. Unique, foreign-key, check, and not-null constraints provide final protection at the storage boundary. Translate constraint violations into domain/API errors.

## Advanced

### 11. Propagation
REQUIRED joins or creates a transaction; REQUIRES_NEW suspends the current transaction and creates an independent one; MANDATORY requires an existing transaction; SUPPORTS runs with one if present. Understand rollback-only propagation and connection usage. REQUIRES_NEW can commit even if the outer transaction later rolls back.

### 12. Lost updates
Two transactions read version N and both write based on stale state. Use @Version optimistic locking, SELECT FOR UPDATE, or conditional updates that include expected version/state. On conflict, reject or retry from a fresh read; do not blindly replay non-idempotent side effects.

### 13. Remote calls in transaction
They extend lock duration, hold connections, couple DB availability to network latency, and cannot be rolled back atomically with the database. Persist intent/state, commit, then call asynchronously or use a saga/outbox with explicit compensation.

### 14. Transactional outbox
Write business state and an outbox row in the same DB transaction. A relay publishes pending rows and marks them delivered. This gives reliable at-least-once publication when correctly operated, not exactly-once end-to-end; consumers deduplicate by event ID.

### 15. Deadlocks and serialization failures
Keep transactions short, access rows in consistent order, index predicates, and avoid unnecessary locks. Detect database-specific retryable error codes and retry the entire transaction with bounded exponential backoff and jitter. Ensure operation idempotency.

## Expert / Staff

### 16. Checkout boundaries
Do not assume a single ACID transaction can include independent inventory and payment systems. Create an order intent, reserve stock, authorize payment, then confirm or compensate. Use durable workflow state, idempotency keys, outbox/inbox, timeouts, and reconciliation. If all data lives in one database and invariant demands atomicity, a local transaction may be appropriate.

### 17. Online migration
Use expand-and-contract: add compatible schema, deploy code that can read/write both representations, backfill in bounded batches, validate counts/checksums, switch reads, stop old writes, then remove obsolete schema in a later release. Plan locks, index creation, rollback, and replication lag.

### 18. Read-your-writes
A command may commit on primary while a query reads a lagging replica. If immediate read-your-writes is required, route that caller to primary or use a version/consistency token. Eventual consistency is acceptable for many projections if UI and API expose pending state.

### 19. Contention diagnosis
Inspect lock waits, transaction duration, deadlock reports, connection pool saturation, slow queries, hot keys, and queueing. Correlate traces with SQL and business operation. Reduce transaction scope, improve indexes, partition hot data, or redesign the invariant.

### 20. JDBC versus JPA
JDBC is suitable for explicit SQL, bulk operations, performance-sensitive paths, complex queries, and predictable mapping. JPA is productive for aggregate persistence and unit-of-work patterns. They can coexist behind repository ports; avoid forcing every query into an ORM abstraction.

## Scenario answers

### 21. Stale calculation
Use optimistic versioning and reject the stale update with a conflict, then recompute from current state if safe. For a critical serialized operation, lock the row before reading/calculating. Never overwrite newer state silently.

### 22. Message published before rollback
Do not publish directly before commit. Write an outbox record in the same transaction and publish after commit via relay. If using transaction synchronization callbacks, understand crash windows; the outbox is the durable solution.

### 23. Five-million-row batch
Use keyset/chunked reads, bounded batch size, short transactions, checkpoints, and idempotent processing. Avoid loading all rows. Commit per chunk with resumable progress; define poison-record handling and rate-limit downstream dependencies.
