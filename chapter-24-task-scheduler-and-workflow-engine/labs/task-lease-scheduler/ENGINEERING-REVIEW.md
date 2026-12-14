# Engineering Review — Task Lease Scheduler

## Queue invariants
A task may be claimed by one current lease at a time. Expired leases can be reclaimed. A stale worker must not release or complete a task after another worker has reclaimed it. Lease ownership requires a unique fencing token, not only a timestamp.

## Lifecycle
```mermaid
stateDiagram-v2
    [*] --> READY
    READY --> LEASED: claim
    LEASED --> COMPLETED: complete with current token
    LEASED --> READY: lease expires
    LEASED --> READY: explicit release
    COMPLETED --> [*]
```

## Test matrix
Empty queue, enqueue validation, claim order, lease expiry boundary, reclaim, stale release, stale completion, simultaneous claims, worker crash, and lease extension.

## Senior-level review
Use a monotonically increasing lease generation/fencing token so an old worker cannot write after expiry and reassignment. Persist queue state; claim atomically (e.g., SELECT FOR UPDATE SKIP LOCKED or conditional update); use visibility timeout, retry count, poison-task handling, dead-letter queue, and idempotent task handlers. Define at-least-once execution semantics.

## Interview extensions
Design delayed and scheduled tasks, priorities, retries, workflow dependencies, cancellation, worker heartbeats, and exactly-once-effect strategies.
