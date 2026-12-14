# Practical Implementation Lab — Domain Modeling and DDD Building Blocks

## Case study
Model a subscription domain with Subscription, Plan, Money, BillingPeriod, SubscriptionId, repository contract and SubscriptionActivated/Cancelled events. Define invariants, aggregate boundaries and cross-aggregate consistency. Explain which rules belong in the aggregate and which require a domain service.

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
Subscription aggregate owns lifecycle and plan reference identity; BillingPolicy evaluates eligibility; repository persists aggregate roots; domain events are emitted after successful state change. Diagram activation and cancellation.

## Acceptance criteria
Value objects are immutable; aggregate root protects invariants; repositories operate on roots; events are facts; consistency boundaries and eventual-consistency assumptions are explicit.

## Interview walkthrough
Explain the requirement, invariants, model, success path, failure path, test strategy, concurrency/persistence implications and trade-offs.