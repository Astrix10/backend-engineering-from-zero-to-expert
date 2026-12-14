# Chapter 24 — Answers and Explanations: Task Scheduler and Workflow Engine

### 1. Scheduler versus workflow
Scheduler determines when work is eligible. Workflow engine tracks multi-step business process state, dependencies, branches, waits, and compensation. A cron trigger alone is not a workflow engine.

### 2. Task run
A durable record of one execution attempt for a task definition/scheduled occurrence. It records identity, status, attempt count, lease, timing, and outcome so retries and audit are possible.

### 3. Durability
In-memory timers disappear on restart and cannot coordinate multiple instances. Persist schedule/run state or use a durable queue so work survives process failure and can be recovered.

### 4. Lease
A time-bounded claim granting a worker temporary ownership. If the worker dies, another worker can reclaim after expiry. Lease alone does not stop a paused worker from resuming later.

### 5. Retry versus exactly-once
Retries can execute a handler more than once. A crash may occur after an external effect but before recording success. Exactly-once across arbitrary systems is not generally available; use at-least-once delivery plus idempotent effects/deduplication.

### 6. Safe claims
Use atomic database updates with status/due-time predicates and row locking/RETURNING, or queue visibility/claim semantics. Assign a unique lease token and expiry. Do not SELECT due rows then UPDATE them in separate unprotected operations.

### 7. Crash after claim
Lease expires and another worker reclaims. The task may have partially executed, so handler must be idempotent or use step-level durable progress and idempotency keys.

### 8. Lease renewal
Long-running work may exceed initial lease. Worker renews while healthy; if renewal fails, it should stop or avoid committing results. Set maximum execution duration and heartbeat policy.

### 9. Recurring schedule/time zones
Persist schedule expression, timezone, and policy for DST gaps/overlaps. Decide whether to skip, shift, or run twice when local time is missing/repeated. Store each occurrence identity to prevent duplicate scheduling.

### 10. Cancellation
Queued task can be marked cancelled before claim. Running cancellation is cooperative: set cancellation requested and handler checks at safe points. Define whether already-completed external side effects can be compensated.

### 11. Fencing tokens
Each claim receives a monotonically increasing token/version. Every state mutation checks that token; after worker B claims with a newer token, stale worker A cannot write. A lease timestamp without fencing is insufficient under pauses and clock anomalies.

### 12. Retry and dead letter
Classify transient/permanent failures, cap attempts, use exponential backoff with jitter, and define overall deadline. Poison tasks move to dead-letter/manual review with diagnostics and replay controls. Avoid infinite retries and hot loops.

### 13. Compensation
A saga/workflow defines compensating actions for completed steps when later steps fail. Compensation is not rollback: it is a new business action and may itself fail. Persist progress and make each compensation idempotent.

### 14. Duplicate external effects
Use stable idempotency keys accepted by provider, deduplication records, outbox/inbox, and reconciliation. Persist intent before call and result after. If provider offers no idempotency/status lookup, document residual duplicate risk.

### 15. Dependencies
Represent prerequisite relations and only make a task eligible when all required predecessors reach accepted terminal states. Fan-out creates child tasks with stable IDs; fan-in aggregates outcomes and applies timeout/failure policy. Prevent cycles or validate DAG at creation.

### 16. Millions/day
Partition schedules/runs by due-time buckets or tenant, index due state, claim bounded batches, and use worker pools with backpressure. Avoid one timer/thread per task. Keep payloads small, externalize large data, and manage retention. Benchmark DB claim contention and queue lag.

### 17. Fairness
Use per-tenant quotas, weighted fair queues, priority aging, and reserved capacity. Prevent one tenant's burst from monopolizing workers. Monitor queue age by tenant/priority.

### 18. Outage recovery
Use exponential backoff with jitter, circuit breakers, bounded reconnect, and staged worker ramp-up. Avoid releasing all expired leases simultaneously; reclaim in batches. Keep enqueue durable and expose backlog age.

### 19. Workflow versioning
Pin each instance to a workflow definition version or provide explicit migration functions. Old instances continue with original semantics unless safely migrated. Never reinterpret persisted step state under incompatible new definitions without a migration plan.

### 20. Observability
Track scheduled lag, queue age, running duration, attempts, lease expirations, stale-token rejections, dead-letter count, step state, and tenant fairness. Provide workflow timeline, correlation IDs, safe input/output summaries, and controlled replay.

### 21. Stale worker
Worker A's lease expires; B claims with fencing token 42 while A holds 41. When A resumes, every state write must include token 41 and fail because current token is 42. External side effects still require idempotency because fencing only protects resources that validate the token.

### 22. Charge then provisioning failure
Persist payment and provisioning steps. If provisioning fails, retry if transient; otherwise issue an idempotent refund/void compensation according to capture state. Record compensation progress and reconcile payment provider. Customer-facing workflow may remain pending until refund outcome is known.

### 23. DST 02:30
On spring-forward, 02:30 may not exist; policy could skip or shift to first valid instant. On fall-back, 02:30 may occur twice; policy could run once using earlier/later offset or twice with distinct occurrence IDs. Make timezone and policy explicit and test both transitions.
