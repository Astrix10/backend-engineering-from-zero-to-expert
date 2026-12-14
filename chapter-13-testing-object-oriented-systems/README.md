# Chapter 13 — Testing Object-Oriented Systems

## Outcomes
Choose test levels intentionally, design testable collaborators, isolate side effects, and verify behavior without coupling tests to implementation details.

## Test portfolio
- **Unit tests:** fast tests of domain objects and isolated policies; no network or database.
- **Component tests:** exercise a component with selected real collaborators and controlled boundaries.
- **Integration tests:** verify contracts with real infrastructure such as PostgreSQL, Kafka, or Redis.
- **Contract tests:** verify provider/consumer expectations at an interface boundary.
- **End-to-end tests:** validate critical user journeys across deployed components; keep few and deterministic.

## Design for testability
Use constructor injection, narrow interfaces, explicit clocks/IDs, deterministic policies, and side-effect boundaries. Avoid static global state, hidden service locators, ambient time, and random values that cannot be controlled.

## Test quality
A good test has clear arrange/act/assert structure, meaningful names, one behavioral reason to fail, deterministic data, and assertions on externally observable outcomes. Prefer state verification for domain behavior; use interaction verification when a collaboration itself is part of the contract.

## Test doubles
- Dummy: passed but unused.
- Stub: returns configured answers.
- Fake: working lightweight implementation.
- Mock: verifies expected interactions.
Use the least powerful double that gives confidence. Excessive mocking creates tests that mirror implementation rather than behavior.

## Lab
Test an order-pricing component with discounts, taxes, currency rules, and clock-dependent promotions. Add repository integration tests with Testcontainers and a contract test for a payment adapter. Inject failures and verify rollback/idempotency.

## Acceptance criteria
- Domain rules are tested without Spring context.
- Persistence behavior is tested against the real database engine.
- Tests cover boundaries, failure paths, concurrency, and duplicate requests.
- No sleeps or dependence on test execution order.
- Test names describe business behavior.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [discount-engine Maven project](labs/discount-engine/README.md) — Java 21+ source and JUnit 5 tests.
