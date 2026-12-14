# Chapter 09 — Interview Questions: Domain Modeling and DDD

## Beginner
1. What problem does domain-driven design solve?
2. Differentiate an entity and a value object.
3. What is ubiquitous language and how do you maintain it?
4. What is an aggregate root?
5. What responsibility does a repository have?

## Intermediate
6. How do you identify aggregate boundaries from business invariants?
7. Why should aggregate internals not be modified directly?
8. Distinguish a domain service from an application service.
9. What is a domain event? How is it different from a command?
10. Why is a generic repository for every entity often harmful?

## Advanced
11. How do you handle a business operation spanning two aggregates?
12. When should a value object include behavior rather than be a primitive wrapper?
13. Explain optimistic concurrency at an aggregate boundary.
14. How do bounded contexts prevent model corruption?
15. What are the risks of an oversized aggregate?

## Expert / Staff
16. Design aggregate boundaries for order, inventory, payment, and shipment.
17. How would you evolve a domain model when a business concept changes meaning across regions?
18. How do you enforce invariants when writes come from APIs, batch jobs, and message consumers?
19. Explain the transactional outbox relationship to domain events.
20. When would you deliberately avoid tactical DDD?

## Scenario / design exercise
21. A cart can contain items from multiple sellers. Sellers have independent fulfilment and cancellation policies. Propose bounded contexts and aggregate boundaries.
22. A subscription renewal charges a payment method and updates entitlement. Identify invariants, aggregates, events, and failure states.
23. A team has hundreds of CRUD entities but no domain behavior. How would you assess whether DDD adds value?
