# Chapter 24 — Practical Workbook: Task Scheduler and Workflow Engine

## Case study
Build a task scheduler with delayed execution, retries, cancellation and multi-step workflow dependencies.

## Implementation tasks
Define task states, scheduling clock, worker lease, retry/backoff, idempotency, cancellation semantics and dependency failure policy. Distinguish in-memory prototype from durable distributed scheduler. Test lease expiry and duplicate worker pickup.

## UML and behavioral model
Model Scheduler, Task, Worker, Lease, RetryPolicy and Workflow. Sequence enqueue → claim lease → execute → acknowledge/retry; state machine includes SCHEDULED, RUNNING, SUCCEEDED, FAILED, CANCELLED.

## Acceptance criteria
Tasks are not concurrently claimed beyond lease policy; retries are bounded; duplicate execution is safe or prevented; cancellation semantics are defined; durability limits are documented.

## Required engineering deliverables
- Java 21+ implementation with Javadoc on public APIs and non-obvious invariants.
- JUnit 5 tests for success, boundary, invalid input and failure behavior.
- A design note with assumptions, alternatives, complexity and trade-offs.
- A runnable Maven build where the chapter is implementation-oriented.
- A short interview walkthrough that explains the design from requirements to tests.

## Review prompts
1. Which invariants must always hold, and who owns them?
2. What happens when a dependency fails or a request is duplicated?
3. What changes when the component becomes concurrent or persistent?
4. Which abstraction is essential, and which would be premature?
5. How would you test the most dangerous edge case deterministically?