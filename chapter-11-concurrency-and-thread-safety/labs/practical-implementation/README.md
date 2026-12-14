# Practical Implementation Lab — Concurrency and Thread Safety

## Case study
Implement a bounded in-memory inventory reservation component under concurrent requests. Define atomicity and visibility requirements, lock scope, safe publication, duplicate request semantics and contention trade-offs. Compare synchronized, Lock and atomic primitives only where appropriate.

## Engineering tasks
1. Clarify assumptions, inputs, outputs, invariants and failure modes.
2. Design cohesive Java types and explicit ports before adding framework code.
3. Implement the smallest useful solution using Java 21+.
4. Add JUnit 5 tests for success, boundary, invalid input, concurrency or dependency failure as applicable.
5. Record alternatives and explain why the chosen design is appropriate.

## Required deliverables
- Requirements and design decision notes.
- Java implementation with Javadoc on public contracts and non-obvious behavior.
- Deterministic unit tests and integration-test plan.
- UML/sequence/state model aligned with implementation.
- Complexity, failure handling and extension trade-off analysis.

## Design model
Show concurrent callers contending for one final unit. Model the critical section and the invariant stockAvailable >= 0. Include timeout/interruption behavior and idempotent reservation lookup.

## Acceptance criteria
No overselling under concurrent tests; shared mutable state has a clear synchronization policy; lock scope is minimal and documented; interruption is preserved; tests use barriers/latches rather than sleeps.

## Interview walkthrough
Explain the requirement, invariants, model, success path, failure path, test strategy, concurrency/persistence implications and trade-offs.