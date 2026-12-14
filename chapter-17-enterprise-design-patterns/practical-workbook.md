# Chapter 17 — Practical Workbook: Enterprise Design Patterns

## Case study
Enterprise order workflow using Repository, Unit of Work, Data Mapper, Service Layer, Domain Event, Specification and Transaction Script where justified.

## Implementation tasks
Implement one or more patterns against a concrete problem. Compare each with a simpler alternative. Explain persistence mapping, transaction scope, reusable business predicates and event delivery.

## UML and behavioral model
Service layer coordinates aggregate repository and unit of work; domain event is recorded through outbox; specification evaluates a reusable predicate. Keep persistence model separate from domain model.

## Acceptance criteria
Each pattern solves a named problem; transaction semantics are explicit; persistence does not leak into domain; reusable specifications remain readable; avoid pattern-for-pattern's-sake.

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