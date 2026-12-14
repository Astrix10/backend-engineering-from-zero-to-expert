# Engineering Review — Unit of Work

## Responsibility
Track changes within one business transaction and coordinate persistence as a single commit boundary. Define duplicate registration, identity map semantics, optimistic version checks, and what happens when persistence fails partway.

## Commit sequence
```mermaid
sequenceDiagram
    participant App
    participant U as UnitOfWork
    participant R as Repository
    participant DB
    App->>U: registerNew/Dirty/Removed
    App->>U: commit()
    U->>R: flush staged changes
    R->>DB: begin transaction + writes
    DB-->>R: commit/rollback
    R-->>U: outcome
    U-->>App: outcome
```

## Test matrix
New/dirty/removed entities, duplicate registration, no-op commit, constraint failure, optimistic conflict, rollback, and cleanup after failed commit.

## Senior-level review
Do not confuse a staged in-memory committer with a durable transaction. The database must provide atomicity. Ensure identity-map consistency and avoid leaking stale objects after rollback. Keep transaction scope short and make commit failure visible to callers.

## Interview extensions
Explain Unit of Work vs Repository vs Identity Map; model optimistic locking; discuss transaction propagation and after-commit events.
