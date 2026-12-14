# Practical Implementation Lab — Service and API Design

## Case study
Design a customer-facing order API. Define resource boundaries, commands versus queries, validation, pagination, optimistic concurrency, idempotency for order submission, stable error responses and API versioning. Keep transport DTOs separate from domain objects.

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
Model HTTP adapter → application service → domain model → repository port. Sequence create order, duplicate idempotency key, validation failure and stale version conflict.

## Acceptance criteria
Contracts are documented; status/error semantics are consistent; retries are safe where promised; pagination is bounded; API DTOs do not leak persistence entities; compatibility policy is stated.

## Interview walkthrough
Explain the requirement, invariants, model, success path, failure path, test strategy, concurrency/persistence implications and trade-offs.