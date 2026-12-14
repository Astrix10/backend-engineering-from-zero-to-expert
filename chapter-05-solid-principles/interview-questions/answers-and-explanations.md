# Chapter — SOLID Principles: Answers and Explanations

These model answers emphasize reasoning over pattern-name memorization. Adapt the examples to the domain in the interview and explain when the technique is not justified.

## 1. Explain Single Responsibility Principle without reducing it to one method per class.

SRP says a module should have one coherent reason to change, often expressed as one group of stakeholders or policy owners. A class may have many methods and still be cohesive if they implement one responsibility. Conversely, a single-method class can still combine unrelated decisions. Split when changes to pricing policy, persistence mapping, and notification delivery are independent.

## 2. How do you apply Open-Closed Principle without speculative abstraction?

Identify a real axis of variation that changes independently, then isolate it behind a stable contract. For example, a DiscountPolicy interface allows new discount algorithms without rewriting checkout orchestration. Do not create extension points for imagined future cases. OCP is about containing change, not forbidding all edits to existing code.

## 3. Explain Liskov Substitution Principle with a backend example.

A subtype must honor the behavioral contract expected of its base type. If a ReadOnlyAccount extends Account but throws from withdraw, code accepting Account can fail unexpectedly; the subtype is not substitutable. Contracts include preconditions, postconditions, invariants, and meaningful error behavior, not just matching method signatures.

## 4. How does Interface Segregation Principle improve client design?

Clients should not depend on methods they do not use. Instead of one Worker interface with read, write, delete, and administer, define narrower capabilities where clients need different subsets. This reduces accidental coupling and makes implementations honest. Avoid splitting interfaces into one-method fragments without a meaningful client boundary.

## 5. Explain Dependency Inversion Principle and distinguish it from dependency injection.

DIP says high-level policy should not depend directly on low-level details; both should depend on abstractions owned by the policy boundary. Dependency injection is a technique for supplying dependencies from outside. A Spring @Autowired field can still violate DIP if business logic depends on a vendor SDK concrete class. Define a domain-facing port and implement it in an infrastructure adapter.

## 6. When does applying SOLID create overengineering?

When principles are interpreted mechanically: one interface per class, one class per method, factories for stable construction, or abstractions with no meaningful contract. The cost is indirection and harder navigation without containing change. Apply principles to real change pressure, complexity, and test boundaries; keep simple code simple.

## 7. How would you diagnose an SRP violation in a Spring service?

Inspect its reasons to change, collaborators, transaction scope, and branching. If one service calculates tax, calls a payment provider, formats email, and updates search indexes, those policies likely evolve independently. Extract domain policies and adapters, while leaving a focused application service to orchestrate the use case. Avoid splitting merely because the class is long.

## 8. Give an example of an OCP-friendly payment or notification design.

Define a PaymentGateway contract for authorize, capture, and refund with provider-neutral request/result types. Each provider adapter maps to its SDK and translates errors. A resolver selects the configured gateway; checkout depends on the contract. Add contract tests to ensure adapters preserve semantics. Provider-specific capabilities should be modeled explicitly rather than hidden behind a lowest-common-denominator interface.

## 9. How can a subtype violate LSP even when every method signature matches?

It may strengthen preconditions, weaken postconditions, violate invariants, or change exception semantics. A Square subtype of a mutable Rectangle can break callers that independently set width and height because maintaining square equality changes the other dimension. In backend APIs, a subtype that silently ignores a supported operation is similarly unsafe.

## 10. How would you review a design that uses interfaces and factories everywhere?

For each abstraction, ask what change it isolates, who owns the contract, and whether there are meaningful substitutable implementations. Check if the factory hides a real construction policy or merely forwards new ConcreteType(). Remove abstractions that add no boundary or variation. Retain those that isolate external systems, policy variants, or important test seams.

## Answer quality checklist
- State the problem the principle or pattern solves.
- Explain the design intent using a concrete backend example.
- Identify trade-offs, failure modes, and testing implications.
- Explain when a simpler design is preferable.
