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
9. [Domain Modeling and DDD Building Blocks](chapter-09-domain-modeling-and-ddd-building-blocks/README.md)
10. [Service and API Design](chapter-10-service-and-api-design/README.md)
11. [Concurrency and Thread Safety](chapter-11-concurrency-and-thread-safety/README.md)
12. [Persistence and Transaction Boundaries](chapter-12-persistence-and-transaction-boundaries/README.md)
13. [Testing Object-Oriented Systems](chapter-13-testing-object-oriented-systems/README.md)
14. [Component-Level Reliability](chapter-14-component-level-reliability/README.md)
15. [Performance-Aware Design](chapter-15-performance-aware-design/README.md)
16. [Extensible and Plugin-Oriented Design](chapter-16-extensible-and-plugin-oriented-design/README.md)
17. [Enterprise Design Patterns](chapter-17-enterprise-design-patterns/README.md)
18. [Refactoring and Design Reviews](chapter-18-refactoring-and-design-reviews/README.md)
19. [LRU Cache](chapter-19-lru-cache/README.md)
20. [Rate Limiter](chapter-20-rate-limiter/README.md)
21. [Notification Engine](chapter-21-notification-engine/README.md)
22. [Parking and Reservation System](chapter-22-parking-and-reservation-system/README.md)
23. [Payment Engine](chapter-23-payment-engine/README.md)
24. [Task Scheduler and Workflow Engine](chapter-24-task-scheduler-and-workflow-engine/README.md)

See [ROADMAP.md](ROADMAP.md) and [docs/learning-method.md](docs/learning-method.md).

## Chapter format
Each complete chapter includes theory, diagrams, runnable examples, labs, exercises, solutions, interview questions, and assessments where relevant. Content is added as substantive learning units rather than empty placeholder folders.

## Run all practical projects

Every chapter lab is an independent Maven project. From the repository root, run all project test suites with:

```bash
bash scripts/verify-labs.sh
```

On Windows PowerShell:

```powershell
.\\scripts\\verify-labs.ps1
```

The scripts continue after an individual project fails and print a final pass/fail summary. GitHub Actions runs the same verification on pushes to `main`, pull requests targeting `main`, and manual dispatches. Each project currently targets Java 21.

## Study workflow
1. Clarify requirements and assumptions.
2. Model domain concepts and invariants.
3. Draw the relevant diagrams.
4. Implement the smallest useful design.
5. Test normal, boundary, and failure behavior.
6. Review cohesion, coupling, complexity, and trade-offs.
7. Explain the design aloud as an interview walkthrough.

This is an evolving engineering curriculum. Examples should compile, exercises should have explicit acceptance criteria, and design choices should include trade-offs.
