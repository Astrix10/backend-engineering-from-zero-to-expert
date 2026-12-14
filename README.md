# Backend Engineering: From Zero to Expert

A practical curriculum for mastering **Backend Low-Level Design (LLD)** with Java. The focus is translating requirements into maintainable object models, APIs, components, and production-quality code.

> Scope: this repository covers backend LLD. Distributed-system topology, capacity planning, and infrastructure architecture belong in the companion Backend HLD track.

## Learning outcomes
- Clarify functional requirements, constraints, assumptions, and edge cases.
- Identify entities, value objects, aggregates, services, and boundaries.
- Apply OOP, SOLID, and design patterns pragmatically.
- Model structure and behavior with UML class, sequence, and state diagrams.
- Design cohesive components, service APIs, and persistence boundaries.
- Handle validation, errors, concurrency, and testing.
- Explain trade-offs in design reviews and interviews.

## Technology baseline
- Java 21+
- Maven
- JUnit 5 and Mockito
- Optional integration testing with Testcontainers
- Mermaid or PlantUML diagrams

## Curriculum
1. [OOP Foundations](chapter-01-oop-foundations/README.md)
2. [Requirements and Domain Discovery](chapter-02-requirements-and-domain-discovery/README.md)
3. [UML and Behavioral Modeling](chapter-03-uml-and-behavioral-modeling/README.md)
4. [Clean Code and Object Collaboration](chapter-04-clean-code-and-object-collaboration/README.md)
5. [SOLID Principles](chapter-05-solid-principles/README.md)
6. [Creational Design Patterns](chapter-06-creational-design-patterns/README.md)
7. [Structural Design Patterns](chapter-07-structural-design-patterns/README.md)
8. [Behavioral Design Patterns](chapter-08-behavioral-design-patterns/README.md)
9. Domain Modeling and DDD Building Blocks
10. Service and API Design
11. Concurrency and Thread Safety
12. Persistence and Transaction Boundaries
13. Testing Object-Oriented Systems
14. Component-Level Reliability
15. Performance-Aware Design
16. Extensible and Plugin-Oriented Design
17. Enterprise Design Patterns
18. Refactoring and Design Reviews
19–24. LRU Cache, Rate Limiter, Notification Engine, Parking/Reservation, Payment Engine, Task Scheduler/Workflow Engine.

See [ROADMAP.md](ROADMAP.md) and [docs/learning-method.md](docs/learning-method.md).

## Chapter format
Each complete chapter includes theory, diagrams, runnable examples, labs, exercises, solutions, interview questions, and assessments where relevant. Content is added as substantive learning units rather than empty placeholder folders.

## Study workflow
1. Clarify requirements and assumptions.
2. Model domain concepts and invariants.
3. Draw the relevant diagrams.
4. Implement the smallest useful design.
5. Test normal, boundary, and failure behavior.
6. Review cohesion, coupling, complexity, and trade-offs.
7. Explain the design aloud as an interview walkthrough.

This is an evolving engineering curriculum. Examples should compile, exercises should have explicit acceptance criteria, and design choices should include trade-offs.
