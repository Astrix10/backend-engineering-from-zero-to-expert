# Chapter 11 — Concurrency and Thread Safety

## Outcomes
Reason about shared mutable state, Java memory visibility, atomicity, synchronization, executor ownership, concurrent collections, and race-safe component design.

## Core mental models
- **Race condition:** result depends on interleaving of operations.
- **Atomicity:** an operation is indivisible relative to competing operations.
- **Visibility:** one thread's writes become observable by another under a happens-before relationship.
- **Ordering:** compiler/JIT/CPU reordering is constrained by the Java Memory Model, not by source-code intuition.
- **Thread safety:** invariants hold under all permitted concurrent interleavings.

## Java Memory Model essentials
- Program order within a thread.
- Monitor unlock happens-before a subsequent lock of the same monitor.
- A volatile write happens-before subsequent reads of that field.
- Thread start/join establish ordering guarantees.
- Final fields have initialization-safety guarantees when construction does not leak this.
- Unsynchronized data races have no reliable visibility/ordering guarantees.

## Choosing a mechanism
- Immutability and confinement first.
- Atomic variables for independent atomic state transitions.
- synchronized/Lock for compound invariants.
- ConcurrentHashMap for concurrent map operations, not arbitrary multi-object transactions.
- BlockingQueue for producer-consumer handoff.
- ExecutorService for bounded task execution and lifecycle management.
- CompletableFuture for composition; control executor choice and failure propagation.

## Common traps
- Check-then-act and read-modify-write races.
- Assuming volatile makes increments atomic.
- Locking on public/interned objects.
- Calling unknown callbacks while holding locks.
- Unbounded thread pools/queues.
- Deadlock from inconsistent lock ordering.
- Ignoring interruption and executor shutdown.
- Using parallel streams for blocking I/O without capacity planning.

## Lab
Implement a thread-safe inventory reservation component. Define stock invariants, compare synchronized and atomic approaches, write deterministic concurrent tests using barriers/latches, and demonstrate oversell prevention. Add timeouts to tests and inspect contention.

## Acceptance criteria
- State ownership and invariants are documented.
- Synchronization protects the complete invariant, not isolated lines.
- No unbounded task submission.
- Interruption and shutdown are handled.
- Tests force concurrency rather than relying on sleeps.


## Practical expansion
- [Practical implementation lab](labs/practical-implementation/README.md)
- [Practical design models](diagrams/practical-models.md)


## Runnable Java implementation
- [inventory-reservation Maven project](labs/inventory-reservation/README.md) — Java 21+ source and JUnit 5 tests.
