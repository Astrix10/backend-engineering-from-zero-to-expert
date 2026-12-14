# Chapter 02 — Requirements and Domain Discovery Interview Bank

## Level 1 — Fundamentals

1. Functional requirement versus quality attribute versus constraint?
2. What is an actor? How is an actor different from a user?
3. What is a use case? What details should it contain?
4. What is a business rule? Give an example from booking or payments.
5. Define an invariant and explain where it should be enforced.
6. Entity versus value object: how do you decide?
7. Why create a domain glossary?
8. What is the difference between a precondition and a postcondition?

## Level 2 — Intermediate

9. A prompt says “design a library system.” What are your first clarifying questions?
10. Why should Book and BookCopy be modeled separately?
11. How do you identify aggregate boundaries?
12. Domain service versus application service: what belongs in each?
13. How do you turn a vague requirement such as “fast search” into a testable quality attribute?
14. What is an alternate flow? Give three failure flows for a booking use case.
15. How do you record assumptions when the interviewer cannot answer every question?
16. How do you avoid turning every noun in a requirement into a class?
17. How do you identify invariants from a natural-language problem?

## Level 3 — Advanced scenarios

18. Two users request the final available seat at the same time. Which requirements and invariants must be clarified before designing?
19. A customer submits the same payment request twice after a timeout. What should the functional contract say?
20. A booking expires while a payment callback is being processed. What domain questions must be answered?
21. A requirement says a user can cancel an order. What lifecycle, authorization, payment, inventory, and timing questions matter?
22. A system has conflicting definitions of “active customer” across teams. How would you discover and resolve the domain language?
23. How do you decide whether a rule belongs in a database constraint, domain object, application service, or more than one place?
24. A design has many validation checks duplicated across controllers and services. How would you consolidate the rules without hiding boundary validation?

## Level 4 — Expert / Staff-level

25. How do you discover domain boundaries in a legacy system where the same concept has different meanings across business units?
26. How would you prioritize clarifying questions when interview time is limited?
27. How do you distinguish a true business invariant from a current implementation limitation?
28. How would you evolve a domain glossary and model when two teams disagree on terminology?
29. How do you capture requirements that involve eventual callbacks, retries, and human intervention without drifting into a full HLD?
30. Explain how you would validate that the model covers the important failure modes before implementation.

## Level 5 — Case exercises

31. Discover requirements for a meeting-room booking component. Produce actors, use cases, invariants, open questions, and acceptance criteria.
32. Discover requirements for a wallet transfer component. Include failure and concurrency scenarios.
33. Discover requirements for an ecommerce cart and checkout flow. Separate pricing, inventory, and payment responsibilities.
34. Review a supplied requirement set and identify ambiguous terms, contradictory rules, and missing postconditions.

## Evaluation rubric

A strong candidate prioritizes high-impact questions, uses precise domain language, separates facts from assumptions, identifies invariants, and converts behavior into testable acceptance criteria. A senior candidate also identifies cross-team terminology conflicts, migration concerns, and operationally important failure cases.
