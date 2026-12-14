# Practical Implementation Lab — Behavioral Design Patterns

## Case study
Design order fulfilment after payment. Inventory allocation, shipment creation and customer updates fail independently. Apply State to lifecycle, Strategy to order-type policy, domain events to post-commit reactions, Command to auditable retryable actions and Chain of Responsibility only for ordered validation.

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
Show fulfilment orchestration, strategy selection, aggregate transition and post-commit OrderFulfilled handling. Include duplicate command delivery and handler failure.

## Acceptance criteria
Invalid transitions are rejected; events represent committed facts; retryable commands use stable idempotency keys; observers cannot mutate the source aggregate; avoid patterns that add no value.

## Interview walkthrough
Explain the requirement, invariants, model, success path, failure path, test strategy, concurrency/persistence implications and trade-offs.