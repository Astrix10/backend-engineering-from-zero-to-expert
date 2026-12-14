# Practical Implementation Lab — Clean Code and Object Collaboration

## Case study
Refactor a God OrderService that validates customers, calculates prices, applies discounts, reserves inventory, charges payment, sends notifications and writes audit records. Extract cohesive policies and ports; retain orchestration in an application service. Add characterization tests before refactoring.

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
Model OrderApplicationService collaborating with OrderValidator, PricingPolicy, InventoryPort, PaymentPort, OrderRepository and NotificationPort. Show the success path and the payment-failure path. Identify which collaborator owns each decision and side effect.

## Acceptance criteria
No collaborator has unrelated responsibilities; observable behavior is preserved; side-effect ordering is explicit; tests cover validation, stock rejection, payment failure and notification failure; abstractions improve cohesion rather than merely splitting files.

## Interview walkthrough
Explain the problem, clarify requirements, state invariants, draw the model, walk through one success and one failure path, discuss concurrency/persistence implications, and justify trade-offs.