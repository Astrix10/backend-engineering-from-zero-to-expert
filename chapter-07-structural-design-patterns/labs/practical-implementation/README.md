# Practical Implementation Lab — Structural Design Patterns

## Case study
Integrate a legacy shipping SDK with vendor DTOs, synchronous calls and inconsistent exceptions. Build an Adapter, Facade, metrics Decorator and optional Proxy for safe read-only serviceability caching. Define cache-key completeness, timeout behavior and exception translation.

## Engineering tasks
1. Clarify assumptions, inputs, outputs, invariants and failure modes.
2. Design cohesive Java types and explicit ports before adding framework code.
3. Implement the smallest useful solution using Java 21+.
4. Add JUnit 5 tests for success, boundary, invalid input, concurrency or dependency failure as applicable.
5. Record alternatives and explain why the chosen design is appropriate.

## Required deliverables
- Requirements and design decision notes.
- Java implementation with Javadoc on public contracts and non-obvious behavior.
- Deterministic unit tests and integration-test plan.
- UML/sequence/state model aligned with implementation.
- Complexity, failure handling and extension trade-off analysis.

## Design model
ApplicationService → ShippingFacade → Decorator → LegacyShippingAdapter → SDK. Show the separate serviceability cache path and mark the integration boundary.

## Acceptance criteria
Vendor types never escape the adapter; decorators preserve contracts; mutating operations are not cached; cache keys include every decision input; errors map to stable application outcomes.

## Interview walkthrough
Explain the requirement, invariants, model, success path, failure path, test strategy, concurrency/persistence implications and trade-offs.