# Practical Implementation Lab — SOLID Principles

## Case study
Build an extensible shipping-quote module supporting STANDARD, EXPRESS and SAME_DAY services. Each strategy has distinct pricing, regions and package constraints. Add a new carrier without rewriting checkout orchestration. Write contract tests proving implementations honor the same preconditions and postconditions.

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
Model CheckoutService depending on ShippingQuoteResolver and ShippingQuote interface, with carrier-specific implementations. Include unsupported-region and invalid-package outcomes. Document where OCP is valuable and where a simple conditional is clearer.

## Acceptance criteria
No carrier-name conditional in stable orchestration; implementations pass shared contract tests; vendor details stay behind adapters; abstractions are justified by real variation; LSP behavior and error semantics are consistent.

## Interview walkthrough
Explain the problem, clarify requirements, state invariants, draw the model, walk through one success and one failure path, discuss concurrency/persistence implications, and justify trade-offs.