# Chapter 03 — UML and Behavioral Modeling Interview Bank

## Level 1 — Fundamentals
1. What problem does a UML class diagram solve?
2. Difference between class diagram and sequence diagram?
3. Explain association, dependency, composition, and generalization.
4. What does multiplicity represent?
5. When should you draw a state machine?
6. What is the purpose of an activity diagram?

## Level 2 — Intermediate
7. Why should a class diagram not list every getter and setter?
8. How do you decide whether a relationship is composition or association?
9. How would you model one Book with many physical BookCopies?
10. What should a sequence diagram show for an API request?
11. How do you represent alternate and failure flows?
12. How do guards and events work in a state machine?
13. How do you keep diagrams synchronized with code?
14. Why is a happy-path sequence insufficient for concurrent operations?

## Level 3 — Advanced scenarios
15. Draw a sequence for order placement involving inventory reservation and payment authorization. Include failure and compensation paths.
16. Model a payment lifecycle with authorization, capture, refund, and failure states. Which transitions are terminal?
17. A class diagram shows a bidirectional association between every object. What maintainability problems can result?
18. A sequence diagram has one application service calling 15 repositories. What design smells might this reveal?
19. Two requests can reserve the same resource. What additional information must the diagram communicate?
20. How would you model an aggregate boundary and prevent callers bypassing the root?
21. When is an activity diagram more useful than a sequence diagram?
22. Review a UML diagram and identify relationships or multiplicities that contradict written requirements.

## Level 4 — Expert / Staff-level
23. How do you use diagrams to align multiple teams without turning them into stale documentation?
24. Which details belong in LLD diagrams versus HLD diagrams?
25. How would you model an asynchronous callback-driven workflow while keeping component diagrams readable?
26. How do you represent compatibility and versioning concerns in a public API model?
27. How would state modeling expose hidden business rules in a legacy codebase?
28. What is your approach when implementation and UML disagree?

## Level 5 — Practical exercises
29. Produce class, sequence, and state diagrams for a parking ticket lifecycle.
30. Model a booking workflow with expiry, payment, cancellation, and concurrent booking attempts.
31. Design a notification component with channel adapters and delivery states.
32. Given a checkout sequence, identify missing responsibilities and rewrite the collaboration model.

## Evaluation rubric
Strong diagrams are requirement-driven, readable, selective, and consistent. Senior-level work exposes invariants and failure behavior. Expert-level work clarifies ownership, concurrency boundaries, evolution, and the distinction between component design and system architecture.
