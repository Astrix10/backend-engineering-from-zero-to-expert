# Chapter 01 — Exercises and Design Drills

For every exercise, submit requirements, invariants, class/API sketch, one diagram where useful, implementation, tests, and a short trade-off note.

## Beginner

1. Model a Money value object with amount and currency. Define equality and valid operations.
2. Refactor a User class with public mutable fields into an encapsulated model.
3. Explain identity versus equality for Customer, Order, and EmailAddress.
4. Model a shopping cart without exposing its mutable item list.
5. Identify which concepts in a small library domain are entities and which are value objects.

## Intermediate

6. Refactor a Bird/Flyable inheritance design that incorrectly forces penguins to implement fly().
7. Implement interchangeable tax policies and test boundary values.
8. Design a Reservation state transition API that rejects invalid transitions.
9. Compare defensive copy, unmodifiable view, and immutable collection for a returned list.
10. Design a NotificationSender boundary and explain which details should be hidden.
11. Identify feature envy in a checkout workflow and move behavior to a better owner.
12. Design equality for an entity before and after persistence assigns an ID.

## Advanced

13. Refactor a 700-line OrderManager into cohesive collaborators while preserving observable behavior.
14. Design an immutable configuration object that safely accepts a mutable input map.
15. Design a concurrent inventory counter. State the race condition in a naïve implementation and compare synchronization with atomic operations.
16. Model payment lifecycle states and prevent illegal transitions.
17. Evaluate an interface-per-class proposal. Identify which interfaces create meaningful substitution seams and which are noise.

## Expert design review

18. Review a proposed class hierarchy for a multi-provider payment component. Identify substitutability and compatibility risks.
19. Given a rich domain model and a simple CRUD requirement, argue for the simplest adequate design.
20. Design a migration plan to replace a legacy shared mutable domain object without a flag-day rewrite.

## Practical implementation

Complete the Bank Account lab. Add tests for null, blank, zero, negative, boundary, and failure cases. Explain why a failed withdrawal leaves the state unchanged.
