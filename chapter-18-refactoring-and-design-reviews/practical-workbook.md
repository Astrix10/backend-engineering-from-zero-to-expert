# Chapter 18 — Practical Workbook: Refactoring and Design Reviews

## Case study
Brittle legacy discount module with hidden side effects and poorly tested behavior.

## Implementation tasks
Add characterization tests, identify code smells, choose small behavior-preserving transformations, extract policy boundaries and record design decisions. Plan rollout, compatibility seam, observability and rollback.

## UML and behavioral model
Show before/after dependency graph and incremental strangler boundary. Sequence: characterize → extract → verify → shadow/dual-run if appropriate → cut over → remove legacy path.

## Acceptance criteria
Each step is test-backed and reviewable; behavior is preserved; decisions record context and consequences; rollout and rollback are considered.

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