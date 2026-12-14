# Chapter 13 — Answers and Explanations

## Beginner

### 1. Test levels
Unit tests isolate a small unit and run quickly. Integration tests verify real boundaries such as database mappings or broker behavior. Component tests exercise a cohesive component with controlled external dependencies. End-to-end tests validate a deployed journey across multiple systems and are slower and more failure-prone.

### 2. Arrange-Act-Assert
Arrange preconditions and collaborators, act once on the behavior under test, then assert observable outcomes. It improves readability and makes failure diagnosis easier. Avoid over-fragmenting tests into many hidden helper steps.

### 3. Test doubles
A dummy is unused, a stub returns configured data, a fake has a lightweight working implementation, and a mock verifies interactions. A spy records calls to a real or wrapped object. These categories describe roles; libraries may combine them.

### 4. Domain logic without Spring
Starting a full application context makes tests slower and couples business rules to configuration. Plain Java domain tests isolate invariants and clarify ownership. Reserve Spring tests for wiring, transactions, and framework integration.

### 5. Flaky test
A flaky test produces different results without a relevant code change. Causes include timing assumptions, shared state, nondeterministic ordering, environment dependence, real network calls, and leaked resources. Fix the source rather than adding retries as a blanket solution.

## Intermediate

### 6. State versus interaction
Use state verification when the result is the contract. Use interaction verification when an interaction itself matters, such as ensuring a payment is not captured twice or a required notification is requested. Avoid asserting incidental call order.

### 7. Time-dependent behavior
Inject Clock and use Clock.fixed or Clock.offset in tests. Avoid direct calls to LocalDateTime.now throughout domain code. Test boundaries such as just-before, exactly-at, and just-after expiry.

### 8. SQL semantics
Use integration tests against the same database engine/version family as production, often with Testcontainers. Mocks cannot validate constraints, isolation, locking, query plans, or dialect behavior. Keep fixtures isolated and clean up deterministically.

### 9. Test pyramid
It suggests many fast unit tests, fewer integration tests, and a small number of end-to-end tests. It is a heuristic, not a law; component and contract tests may be central in service architectures. Optimize for fast, reliable feedback and meaningful confidence.

### 10. Exceptions and validation
Assert exception type and stable error code/message where part of the contract. Test invalid inputs at the layer that owns the rule. Avoid asserting full stack traces or brittle framework-generated messages.

## Advanced

### 11. Excessive mocking
Mocks encode the current call graph, so harmless refactoring breaks tests while real integration defects remain undetected. Prefer real domain objects, fakes for stable ports, and a smaller number of boundary interaction tests.

### 12. Contract tests
Integration tests verify a component against actual infrastructure. Contract tests verify that consumers and providers agree on message/API shape and semantics. They catch compatibility drift earlier than full end-to-end tests but do not prove deployment behavior.

### 13. Concurrent invariants
Coordinate threads with barriers/latches and force the race window. Assert the invariant after all tasks complete, use timeouts, and repeat. Avoid Thread.sleep because it neither guarantees ordering nor makes the test deterministic.

### 14. Async publication
Use a test broker or controlled publisher, await a specific event with bounded timeout, and assert event identity/payload. Verify outbox state transitions and duplicate delivery. Avoid arbitrary sleeps and avoid coupling to internal polling intervals.

### 15. Rollback and idempotency
Run integration tests that trigger a failure after an earlier write and verify all transactional changes rolled back. Retry the same idempotency key and assert one business effect and a stable response. Include concurrent duplicate attempts.

## Expert / Staff

### 16. Payment test strategy
Unit-test amount/currency rules and state transitions; component-test orchestration with provider fakes; contract-test provider request/response mapping; integration-test persistence, outbox, and idempotency; sandbox-test provider-specific behavior; keep a few end-to-end checkout journeys. Inject timeout, decline, duplicate callback, and unknown outcome cases.

### 17. Slow/flaky suite
Collect duration and failure telemetry, classify by test layer, remove shared mutable fixtures, parallelize only isolated tests, replace sleeps with synchronization, use containers for infrastructure, and split fast feedback from full regression. Preserve coverage while refactoring; do not delete tests solely to improve runtime.

### 18. Avoid private implementation coupling
Assert public behavior and domain outcomes. Avoid reflection into private fields, exact internal call sequences, and verifying every collaborator invocation. Tests should survive refactoring that preserves the contract.

### 19. Mutation testing
Mutation tools introduce small code changes (negated conditions, altered returns) and measure whether tests detect them. Surviving mutants reveal weak assertions or uncovered logic. Review equivalent mutants and prioritize critical domain rules rather than chasing a perfect score.

### 20. E2E selection
Choose high-value journeys with broad integration risk: purchase, payment recovery, authentication, cancellation, and critical permissions. Keep scenarios stable, observable, and representative. Do not duplicate every unit-level edge case at E2E level.

## Scenario answers

### 21. CI time zone/order failure
Use fixed clocks, explicit ZoneId, UTC persistence conventions, isolated data, unique test identifiers, and deterministic ordering with tie-breakers. Remove shared static fixtures and test parallel execution. Reproduce CI environment locally where possible.

### 22. Ambient dependencies
Inject Clock, ID generator, and cache interface. Provide deterministic implementations in tests. Keep static constants only when truly immutable; avoid static mutable caches or reset them through explicit lifecycle. This makes behavior reproducible and dependencies visible.

### 23. At-least-once consumer
Deliver the same event multiple times and assert only one effect. Simulate crash after DB commit but before acknowledgement, then redeliver. Persist processed event IDs or use unique business keys in the same transaction as the effect. Verify retry and dead-letter behavior.
