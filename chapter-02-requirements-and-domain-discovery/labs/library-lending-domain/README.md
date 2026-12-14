# Runnable Lab — Library Lending Domain

A Java 21+ Maven implementation of the Chapter 02 discovery case. It deliberately models an individual physical `BookCopy`, not a bibliographic `Book` aggregate.

## Run

```bash
mvn test
```

## Structure

- `domain/Member`: member identity and account status.
- `domain/BookCopy`: physical-copy lifecycle and guarded transitions.
- `domain/Loan`: borrowing identity, due instant, return and overdue behavior.
- `domain/BorrowingPolicy`: active-loan limit, account eligibility and loan duration.
- Repository interfaces: persistence ports, not database implementations.
- `application/LendingApplicationService`: borrow/return use-case orchestration.
- `LendingApplicationServiceTest`: deterministic JUnit 5 tests with an injected fixed clock and in-memory test adapters.

## Explicit rules implemented

1. Only active members may borrow.
2. A member with an overdue active loan is blocked.
3. A member cannot exceed the configured active-loan limit.
4. A physical copy can have at most one active loan.
5. Only an AVAILABLE copy can be checked out.
6. A returned undamaged copy becomes AVAILABLE; a damaged copy becomes DAMAGED.
7. A loan due instant must be after its start instant; duplicate returns are rejected.

The sample assumes a 14-day loan period in tests. Production policy should be configured from confirmed business rules, not hard-coded in an adapter.

## Important production boundary

This project is an in-memory domain/application example, not a production lending service. The synchronized application methods serialize calls only within one service instance/JVM. A production adapter must coordinate the copy update and loan insert in one database transaction, enforce a unique active-loan-per-copy invariant (for example with a suitable database constraint/model), and handle optimistic/pessimistic concurrency across instances. In-memory test repositories do not prove those guarantees.

The in-memory adapters live inside the test class to keep infrastructure out of the domain module. Replace them with repository adapters for a database integration exercise.

## Suggested extensions

- Add reservation/waitlist behavior without conflating a reservation with a loan.
- Add librarian overrides with authorization and audit records.
- Add loan renewal policy and renewal limits.
- Add persistence integration tests that race two borrowers for one copy.
- Add an idempotency key for retried borrow commands.

## Senior engineering review

See [ENGINEERING-REVIEW.md](ENGINEERING-REVIEW.md) for design invariants, interaction diagrams, test matrix, production trade-offs, and SDE-2/SDE-3 interview extensions.
