# Chapter 16 — Practical Workbook: Extensible and Plugin-Oriented Design

## Case study
Notification platform with email, SMS and push channels supplied by built-in or independently developed plugins.

## Implementation tasks
Define capability contracts, plugin registration, configuration validation, lifecycle, compatibility/versioning and failure isolation. Handle missing, disabled or incompatible plugins explicitly.

## UML and behavioral model
PluginRegistry resolves a NotificationChannel capability for NotificationDispatcher. Show discovery/registration and dispatch, including missing plugin and plugin failure.

## Acceptance criteria
Core orchestration is independent of plugins; contracts are versioned and tested; failures are isolated; configuration is validated; extensions cannot mutate internal state.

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