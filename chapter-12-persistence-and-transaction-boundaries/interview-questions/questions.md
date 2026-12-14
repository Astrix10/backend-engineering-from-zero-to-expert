# Chapter 12 — Interview Questions: Persistence and Transaction Boundaries

## Beginner
1. Explain ACID.
2. What is a transaction boundary?
3. What is the difference between flush and commit?
4. Why should business logic not depend directly on ORM entities?
5. What is the N+1 query problem?

## Intermediate
6. Compare optimistic and pessimistic locking.
7. Explain dirty read, non-repeatable read, and phantom read.
8. How should a money transfer transaction be designed?
9. What does Spring @Transactional actually do?
10. Why are database constraints necessary when application validation exists?

## Advanced
11. How do transaction propagation modes affect nested service calls?
12. What causes lost updates and how do you prevent them?
13. Why should remote calls generally not occur inside DB transactions?
14. Explain the transactional outbox and its delivery guarantees.
15. How do you handle deadlocks and serialization failures?

## Expert / Staff
16. Design transaction boundaries for checkout spanning order, inventory, and payment.
17. How would you migrate a large table with no downtime?
18. Explain read-your-writes and consistency choices for command/query paths.
19. How do you diagnose transaction contention in production?
20. When would you choose JDBC over JPA?

## Scenarios
21. A service reads an entity, performs a long calculation, then updates it. Another request updates the same row first. What should happen?
22. A message is published successfully but the DB transaction rolls back. How do you prevent this inconsistency?
23. A batch job processes 5 million rows. How do you bound memory, locks, and rollback scope?
