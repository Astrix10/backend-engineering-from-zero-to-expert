# Chapter 21 — Practical Workbook: Notification Engine

## Case study
Build a notification dispatch engine with templates, user preferences, channels, retries and delivery status.

## Implementation tasks
Separate Notification, Template, PreferencePolicy, Channel adapter, Dispatcher and DeliveryRepository. Add idempotency, retry classification, dead-letter handling, quiet hours and provider rate limits. Test duplicate submissions and partial channel failures.

## UML and behavioral model
Sequence: command accepted → preference evaluation → template render → channel dispatch → delivery status. Show retryable versus permanent provider failure and idempotency check.

## Acceptance criteria
Provider SDKs are isolated; preferences and quiet hours are enforced; retries are bounded; duplicate commands do not create duplicate sends; delivery state is auditable.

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