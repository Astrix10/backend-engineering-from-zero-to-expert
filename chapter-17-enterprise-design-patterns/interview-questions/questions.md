# Chapter 17 — Interview Questions: Enterprise Design Patterns

## Beginner
1. What is a Transaction Script?
2. Compare Transaction Script and Domain Model.
3. What is a Service Layer?
4. What is a Data Transfer Object?
5. What problem does a Gateway solve?

## Intermediate
6. Compare Active Record and Data Mapper.
7. What is Unit of Work?
8. What is Identity Map and how does it prevent inconsistent in-memory state?
9. How does Repository differ from DAO?
10. When is Table Module appropriate?

## Advanced
11. How do Service Layer and Domain Model responsibilities interact?
12. Why can multiple persistence abstractions create accidental complexity?
13. How do you map domain objects to relational schemas?
14. How should a gateway represent unknown outcomes?
15. How do you decide between a rich domain model and transaction scripts?

## Expert / Staff
16. Design an invoice application using appropriate enterprise patterns.
17. A legacy system uses Active Record everywhere. How would you introduce a domain boundary incrementally?
18. How do Unit of Work and database transactions differ?
19. How do you prevent an anemic model when using a Service Layer?
20. How do you evaluate whether a pattern improved maintainability?

## Scenarios
21. Business rules are duplicated across three controllers and a nightly job. Propose a migration.
22. A repository returns ORM entities that leak into API serialization. Refactor the boundary.
23. A domain operation requires two gateways and a DB update. Assign responsibilities and transaction boundaries.
