# Chapter 18 — Answers and Explanations

## Beginner

### 1. Refactoring
Refactoring changes internal structure while preserving externally observable behavior. It aims to improve readability, cohesion, coupling, or changeability without changing what the software does.

### 2. Refactoring versus rewrite
Refactoring is incremental and behavior-preserving; a rewrite replaces implementation and often changes risk profile. Rewrites discard accumulated edge-case behavior and require migration. Prefer incremental refactoring unless constraints make the existing design untenable.

### 3. Code smells
Examples include long methods, duplicated logic, god objects, feature envy, primitive obsession, and shotgun surgery. They signal possible design pressure, not automatic defects. Confirm impact and change patterns before applying a refactoring.

### 4. Tests first
Tests provide a behavioral safety net and expose hidden assumptions. For legacy code, characterization tests capture current behavior—even undesirable behavior—so intended changes can be separated from accidental regressions.

### 5. Useful review
A useful review focuses on correctness, security, maintainability, tests, and operational risk. Comments should explain impact and offer a path forward. Distinguish blocking defects from preferences and nits.

## Intermediate

### 6. Refactoring moves
Extract Method names a cohesive operation; Move Method relocates behavior to the object with the relevant data/responsibility; Replace Primitive with Value Object introduces a type that owns validation and semantics. Each should preserve behavior and have tests.

### 7. Characterization tests
They document what the system currently does when formal requirements are missing. They are especially useful before changing legacy code. Later, tests can be updated intentionally when behavior is meant to change.

### 8. Duplicate rules
Add tests for each path, identify the canonical rule, extract it into domain behavior/policy, route callers through it, then delete duplicates. Preserve transaction and error semantics and deploy in manageable increments.

### 9. Remove abstraction
Remove it when there is only one stable implementation, no meaningful boundary, and indirection makes the code harder to understand. Keep interfaces where they represent a domain port, security boundary, or independently varying capability.

### 10. Mixed PR
Ask for separation into behavior-preserving refactor and feature change where practical. This improves reviewability and rollback. If separation is impossible, require explicit behavior tests and a clear diff narrative.

## Advanced

### 11. God object
Map responsibilities, data ownership, change frequency, and dependency graph. Extract cohesive capabilities behind narrow interfaces, move invariants with their data, and migrate callers incrementally. Avoid splitting solely by method count into many pass-through classes.

### 12. Public API refactor
Add compatible behavior first, migrate clients, instrument usage, deprecate old contract with timeline, then remove in a breaking version. Use adapters where necessary and maintain contract tests.

### 13. Strangler migration
Introduce a new boundary around one capability, route a controlled subset of operations to the new implementation, compare behavior, and gradually migrate callers/data. Keep rollback and ownership clear; avoid dual writes without reconciliation.

### 14. Smell versus trade-off
A smell is evidence of possible cost; a trade-off is an intentional choice under constraints. Ask whether it causes repeated defects, change friction, or operational risk. Document why a less ideal design is acceptable now and what signal would trigger change.

### 15. Design disagreement
Restate shared goals and constraints, list alternatives and consequences, identify reversible versus irreversible decisions, prototype or measure uncertain claims, and record the decision. Escalate only when ownership or risk requires it.

## Expert / Staff

### 16. Payment refactoring
First map payment states, provider interactions, duplicate charge risks, and reconciliation paths. Add characterization and provider contract tests, introduce stable operation IDs/idempotency, extract one adapter or policy at a time, and preserve audit trail. Use shadow comparison only where safe; never double-charge in a test rollout.

### 17. Debt prioritization
Prioritize by expected risk and cost: incident frequency, security exposure, change lead time, delivery blockage, and ownership. Tie work to business outcomes and allocate capacity. Avoid ranking debt solely by code complexity or age.

### 18. Evidence for abstraction
Show repeated variation, multiple consumers, clear contract, testability or deployment benefit, and lower total change cost. A speculative framework should not be justified by hypothetical future use cases.

### 19. Velocity and design
Use small continuous refactors near feature work, automate quality checks, maintain ownership, and measure lead time/defects. Avoid large cleanup branches disconnected from product work. Set explicit time for systemic hotspots.

### 20. Concurrency/transaction review
Identify invariants, shared mutable state, transaction boundaries, lock ordering, isolation assumptions, retry behavior, idempotency, deadlock handling, and failure recovery. Ask for deterministic tests and database-backed integration tests.

## Scenario answers

### 21. Large service decomposition
Map use cases and change ownership, add characterization tests, identify cohesive domain capabilities, extract one boundary at a time, and route through an application facade. Keep data ownership explicit and avoid shared mutable entity graphs. Measure dependency reduction and preserve rollback paths.

### 22. Concurrent behavior changed
Unit tests likely missed interleavings, visibility, atomicity, or transaction isolation. Add concurrency tests with barriers and integration tests against real DB locking/version semantics. Review whether a formerly synchronized method or transaction boundary was altered.

### 23. Stuck review
Write down decision criteria, compare options against them, identify unknowns, and run a small experiment if evidence can resolve it. Choose the simplest reversible option, document rationale, and set a revisit trigger. Avoid endless preference debates.
