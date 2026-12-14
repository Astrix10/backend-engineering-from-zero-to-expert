# Chapter 01 — OOP Interview Bank (Product-Company Level)

Answer using: definition → concrete example → design consequence → trade-off. Avoid memorized one-line definitions.

## Level 1 — Fundamentals

1. What is an object? Explain identity, state, and behavior with an Order example.
2. Class versus object; can two objects of the same class have different state?
3. Encapsulation versus abstraction: what problem does each solve?
4. What is runtime polymorphism in Java? Explain dynamic method dispatch.
5. Overloading versus overriding; which is resolved at compile time?
6. What is the difference between an interface and an abstract class?
7. Explain association, composition, and inheritance with backend examples.
8. What is immutability? Does declaring a field final make an object immutable?
9. What are cohesion and coupling?
10. What is the difference between object identity and value equality?

## Level 2 — Intermediate design reasoning

11. When would you choose composition over inheritance? Give an example where inheritance creates fragility.
12. Why is a public setter for every field often a poor domain API?
13. Explain Tell, Don't Ask. When can applying it too aggressively make code harder to understand?
14. How do you protect an internal collection from external mutation?
15. What is aliasing? Describe a production bug it can cause.
16. How should equals and hashCode be designed for a value object?
17. What risks arise when mutable fields participate in equals/hashCode?
18. When is an interface useful even if there is only one implementation?
19. When is an interface unnecessary abstraction?
20. Explain the difference between an entity and a value object.
21. What is an anemic domain model? Is it always wrong?
22. How do you decide whether behavior belongs in an entity, domain service, or application service?

## Level 3 — Advanced / SDE-2 and Senior scenarios

23. A CheckoutService has 14 dependencies and 900 lines. How would you investigate and refactor it without changing behavior?
24. A base class has 12 subclasses, and each overrides several methods. What signs suggest the hierarchy is unstable?
25. A method accepts a string status and has a large switch statement. Would you use an enum, State pattern, Strategy, or polymorphism? What requirements change your choice?
26. A method returns a mutable list held internally. Compare defensive copy, unmodifiable view, and exposing query methods.
27. A domain object is shared across request threads. Which properties make it safe or unsafe?
28. A service performs business calculations by reading fields from five domain objects. How would you identify feature envy and redistribute responsibilities?
29. A class has one public method and many private helpers. Is it necessarily violating SRP? Explain.
30. You need to add a new payment provider. Which existing types should change, and how can the design limit change impact?
31. Two objects are equal before persistence but receive different generated IDs after saving. How should equality behave across the lifecycle?
32. A developer introduces an interface for every class to improve testability. What problems can this create?

## Level 4 — Expert / Staff-level discussion

33. Describe how you would identify domain boundaries in a legacy service with duplicated business rules.
34. How do you balance rich domain modeling against a simple transactional CRUD service?
35. Explain how you would evolve a public object model without breaking existing consumers.
36. When can inheritance be appropriate in a framework or library API, and what compatibility obligations does it create?
37. How do you design object ownership and mutability in a high-throughput concurrent component?
38. How would you review a proposed abstraction that has one implementation today but several expected variants?
39. Explain a refactoring where reducing coupling increased indirection. How would you decide whether the trade-off was worthwhile?
40. How do you keep domain logic independent of Spring while still using dependency injection and transactions?

## Level 5 — Machine-coding / design exercises

41. Design a thread-safe in-memory inventory reservation component. State invariants, API, object responsibilities, and tests.
42. Design a configurable pricing engine supporting fixed, percentage, and member-specific discounts.
43. Refactor a monolithic notification service supporting email, SMS, and push into cohesive components.
44. Design a reservation lifecycle with expiry, cancellation, confirmation, and audit history.
45. Implement a Money value object with currency-safe arithmetic, equality, comparison, and tests.

## Interviewer evaluation rubric

- Weak: lists definitions, creates classes for every noun, uses inheritance for code reuse, ignores invariants.
- Developing: identifies basic objects and patterns but cannot explain trade-offs or edge cases.
- Strong: assigns responsibilities coherently, protects invariants, tests behavior, and uses abstractions selectively.
- Senior: anticipates change, compatibility, concurrency, lifecycle complexity, and migration risk.
- Staff: explains organizational boundaries, long-term evolution, consistency of domain rules, and cost of abstraction across teams.
