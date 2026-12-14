# Chapter 14 — Practical Workbook: Component-Level Reliability

## Case study
External tax-calculation dependency with variable latency, transient failures and permanent validation errors.

## Implementation tasks
Implement timeout, bounded retries with backoff/jitter, circuit breaker, bulkhead and explicit fallback policy. Classify errors; make fail-open versus fail-closed a business decision. Inject time and randomness for deterministic tests.

## UML and behavioral model
Request path passes through bulkhead and circuit breaker to provider adapter. Model CLOSED, OPEN and HALF_OPEN states; show fast failure while open and a bounded probe in half-open state.

## Acceptance criteria
Retries are bounded and only used for safe operations; timeouts cap resource occupancy; fallback preserves correctness; circuit state is testable; metrics distinguish dependency errors from business rejections.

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