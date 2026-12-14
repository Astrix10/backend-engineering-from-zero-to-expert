# Chapter 13 — Interview Questions: Testing Object-Oriented Systems

## Beginner
1. Differentiate unit, integration, component, and end-to-end tests.
2. What is the Arrange-Act-Assert pattern?
3. What are mocks, stubs, fakes, and dummies?
4. Why should domain logic be testable without Spring?
5. What makes a test flaky?

## Intermediate
6. When should you verify state versus interactions?
7. How do you test time-dependent behavior?
8. How do you test repository code that depends on SQL semantics?
9. What is the test pyramid and what are its limitations?
10. How do you test exception and validation behavior?

## Advanced
11. Why can excessive mocking reduce confidence?
12. How do contract tests complement integration tests?
13. How do you test concurrent invariants deterministically?
14. How should tests handle asynchronous event publication?
15. How do you test transaction rollback and idempotency?

## Expert / Staff
16. Design a test strategy for a payment service with provider adapters.
17. A suite has 30-minute runtime and intermittent failures. How do you improve it safely?
18. How do you prevent tests from becoming coupled to private implementation?
19. How would you introduce mutation testing and interpret its results?
20. How do you decide which end-to-end journeys deserve coverage?

## Scenarios
21. A test passes locally but fails in CI due to time zones and ordering. Diagnose and fix it.
22. A service uses current time, random IDs, and static caches. Refactor for testability.
23. A message consumer is at-least-once. Design tests for duplicate delivery and crash recovery.
