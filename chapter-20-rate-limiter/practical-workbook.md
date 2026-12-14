# Chapter 20 — Practical Workbook: Rate Limiter

## Case study
Design a per-client rate limiter supporting configurable quotas and burst behavior.

## Implementation tasks
Implement token bucket and fixed/sliding-window alternatives. Inject Clock; define key cardinality, cleanup, concurrency, distributed coordination and HTTP retry hints. Test exact boundary, refill, burst, clock behavior and concurrent callers.

## UML and behavioral model
Model RateLimiter interface with TokenBucket implementation and Clock dependency. Sequence request → bucket lookup → refill → consume/reject. State diagram captures available token count and refill progression.

## Acceptance criteria
No quota overshoot under concurrency; time is deterministic in tests; memory cleanup is bounded; algorithm trade-offs and distributed limitations are explicit.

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