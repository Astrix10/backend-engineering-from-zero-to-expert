# Practical Implementation Lab — Creational Design Patterns

## Case study
Build payment connector construction. Validate provider configuration, use a factory to create provider adapters, a builder for immutable complex payment requests, and dependency injection/container lifecycle for expensive SDK clients. Explain why a global Singleton is not the default answer.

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
Model PaymentGatewayFactory creating adapters that implement PaymentGateway. Show configuration validation, connector construction and request execution. Document object lifecycle, mutability and thread-safety assumptions.

## Acceptance criteria
Invalid configurations cannot create partially valid objects; provider SDK types do not leak into core code; factories are deterministic and tested; request objects are immutable; lifecycle and reuse are documented.

## Interview walkthrough
Explain the problem, clarify requirements, state invariants, draw the model, walk through one success and one failure path, discuss concurrency/persistence implications, and justify trade-offs.