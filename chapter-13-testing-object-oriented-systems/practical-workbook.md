# Chapter 13 — Practical Workbook: Testing Object-Oriented Systems

## Case study
Pricing and checkout module with policy, application service, provider adapter and persistence integration.

## Implementation tasks
Build unit, contract, integration and focused end-to-end tests. Use fakes for domain ports, mocks only for meaningful interaction contracts, and Testcontainers for database behavior. Add mutation-oriented edge cases.

## UML and behavioral model
Test pyramid: policy unit tests → application service tests → adapter contract tests → database integration tests → small end-to-end smoke suite. Mark the boundary under test in each suite.

## Acceptance criteria
Tests are deterministic and behavior-oriented; invariants and failures are covered; no excessive mocking of internal calls; test data is readable; timing assumptions are controlled.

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