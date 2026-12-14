# Chapter 23 — Practical Workbook: Payment Engine

## Case study
Design payment authorization, capture, void and refund around an unreliable external provider.

## Implementation tasks
Model Payment aggregate/state machine, Money, idempotency key, provider adapter, ledger entries and webhook handling. Distinguish authorization from capture; classify unknown outcomes; reconcile provider status rather than blindly retrying.

## UML and behavioral model
Sequence: create intent → authorize → capture; include timeout with unknown provider outcome and asynchronous webhook reconciliation. State machine: CREATED, AUTHORIZED, CAPTURED, VOIDED, REFUNDED, FAILED.

## Acceptance criteria
Amounts/currencies are validated; transitions are legal; idempotency prevents duplicate financial actions; unknown outcomes are reconciled; audit trail and provider boundary are explicit.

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