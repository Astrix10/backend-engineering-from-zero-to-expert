# Chapter 12 — Persistence and Transaction Boundaries

## Outcomes
Design persistence adapters and transaction boundaries that preserve domain invariants, handle concurrent updates, and avoid coupling business logic to ORM behavior.

## Core concepts
- Repository ports express aggregate persistence needs; adapters implement them with JPA/JDBC.
- Transaction boundaries normally align with one application use case and one consistency boundary.
- ACID properties describe transaction guarantees; isolation levels determine which anomalies are prevented.
- Optimistic locking detects conflicting updates; pessimistic locking coordinates access by holding database locks.
- Constraints are correctness mechanisms, not merely schema documentation.
- The transactional outbox coordinates database state and message publication.

## Transaction design checklist
1. Identify the invariant and rows/tables participating.
2. Choose the smallest transaction that protects it.
3. Avoid network calls and user interaction inside database transactions.
4. Make isolation and locking assumptions explicit.
5. Handle deadlocks and serialization failures with bounded retries where safe.
6. Ensure retries are idempotent.
7. Verify behavior against the production database engine, not only mocks.

## ORM pitfalls
- N+1 queries and accidental eager graph loading.
- Lazy initialization outside transaction.
- Detached entity updates and lost-update behavior.
- Cascades that delete more than intended.
- Open Session in View hiding query boundaries.
- Treating flush as commit.
- Assuming @Transactional works on self-invocation or private methods in proxy-based Spring configurations.

## Lab
Implement a transfer between two accounts. Enforce positive amount, same-currency transfer, sufficient funds, atomic debit/credit, optimistic versioning, and audit record. Add concurrent transfer tests and a failure-injection test proving rollback.

## Acceptance criteria
- Transaction boundary is visible at application-service level.
- Constraints backstop application validation.
- External calls occur outside long-running DB transactions.
- Locking and retry policy are documented.
- Tests exercise actual database semantics using integration infrastructure.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [transactional-order-store Maven project](labs/transactional-order-store/README.md) — Java 21+ source and JUnit 5 tests.
