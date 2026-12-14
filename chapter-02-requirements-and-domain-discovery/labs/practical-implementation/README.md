# Practical Implementation Lab — Requirements and Domain Discovery

## Case study
Library lending: discover actors, goals, functional requirements, quality attributes, constraints, assumptions and unanswered policy questions. Distinguish bibliographic Title from lendable BookCopy. Define member eligibility, maximum active loans, overdue blocking, copy availability, damaged/lost/withdrawn states and return behavior. Deliver requirements.md, glossary.md, open-questions.md, use-case flows and acceptance criteria before coding.

## Engineering tasks
1. Record the assumptions, actors, commands, queries and business rules relevant to the case.
2. Define the core domain types and their invariants before implementing orchestration.
3. Implement the smallest useful Java 21+ model; keep infrastructure behind interfaces.
4. Add JUnit 5 tests for success, boundary, invalid input, state conflict and dependency failure.
5. Add a short design note comparing at least two viable alternatives.

## Required artefacts
- Requirements and decision log.
- Java source with Javadoc on public types and non-obvious behavior.
- Unit tests with deterministic time and no network dependency.
- A runnable Maven project or clear integration instructions.
- A concise design-review note covering complexity, coupling, failure handling and future extension.

## Design models
Model a borrow request from Member through LendingApplicationService and BorrowingPolicy to BookCopy and LoanRepository. Include success, member-ineligible, copy-unavailable and persistence-conflict flows. Add a state model for BookCopy: AVAILABLE, ON_LOAN, DAMAGED, LOST, WITHDRAWN. Every diagram element must trace to a discovered rule.

## Acceptance criteria
Requirements have stable IDs and observable acceptance criteria; assumptions and out-of-scope behavior are explicit; alternate flows and invariants are documented; tests cover loan limits, overdue rules, duplicate borrowing and return edge cases.

## Interview walkthrough
Explain the problem, clarify requirements, state invariants, draw the model, walk through one success and one failure path, discuss concurrency/persistence implications, and justify trade-offs.

## Runnable Java implementation
See the [Java 21+ Maven library lending project](../library-lending-domain/README.md) for domain code, application orchestration, JUnit 5 tests and implementation diagrams.
