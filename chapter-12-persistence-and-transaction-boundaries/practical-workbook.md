# Chapter 12 — Practical Workbook: Persistence and Transaction Boundaries

## Case study
Order placement with order, lines, inventory reservation and outbox records.

## Implementation tasks
Define transaction boundaries, constraints, optimistic locking, rollback and event publication. Build repository contracts and persistence adapters. Test duplicate commands, stale versions, rollback and outbox recovery.

## UML and behavioral model
Application transaction writes aggregate changes and outbox record atomically. A publisher reads committed outbox rows and a consumer deduplicates by event ID. Never call remote payment or messaging services while holding a long database transaction.

## Acceptance criteria
Database constraints enforce invariants; external calls are outside long transactions; events are not published before commit; retries and duplicates are safe.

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