# Backend LLD Roadmap

## Phase 1 — Foundations
1. OOP: classes, objects, identity, state, behavior, encapsulation, abstraction, inheritance, polymorphism, composition.
2. Requirements discovery: actors, use cases, business rules, constraints, assumptions, edge cases.
3. UML: class, sequence, activity, state, and component diagrams.
4. Clean code: cohesion, coupling, information hiding, dependency direction, refactoring.
5. SOLID: SRP, OCP, LSP, ISP, DIP and their failure modes.

## Phase 2 — Design toolkit
6. Creational patterns: Factory Method, Abstract Factory, Builder, Singleton.
7. Structural patterns: Adapter, Decorator, Facade, Composite, Proxy, Bridge.
8. Behavioral patterns: Strategy, Observer, Command, State, Template Method, Chain of Responsibility.
9. Domain modeling: entities, value objects, aggregates, repositories, domain services, invariants.
10. Service/API design: DTOs, validation, error contracts, idempotency at component boundaries, versioning basics.

## Phase 3 — Production-grade components
11. Concurrency: race conditions, locks, atomicity, immutability, concurrent collections, executors, safe publication.
12. Persistence: mapping, repository boundaries, unit of work concepts, transaction boundaries, locking.
13. Testing: unit tests, test doubles, contract-oriented tests, integration tests.
14. Component reliability: timeouts, retries, bulkheads, resource lifecycle, graceful failure.
15. Performance: complexity, allocation, profiling, caching within a component, avoiding speculative optimization.

## Phase 4 — Expert practice
16. Extensibility: extension points, configuration, registries, composition roots, compatibility.
17. Enterprise patterns: service layer, DTO, mapper, specification, domain events, application services.
18. Refactoring and design reviews: code smells, incremental redesign, decision records, review checklists.

## Phase 5 — Case studies
19. LRU Cache; 20. Rate Limiter; 21. Notification Engine; 22. Parking Lot / Reservation; 23. Payment Processing Engine; 24. Task Scheduler / Workflow Engine.

## Completion criteria
For each chapter, explain the problem and when not to use the technique, draw the model, implement a baseline and extension, test boundaries and failures, discuss trade-offs, and present a 5–10 minute design walkthrough.
