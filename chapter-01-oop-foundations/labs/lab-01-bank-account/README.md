# Lab 01 — Bank Account Domain Object (Runnable Maven Project)

## Objective
Implement a small domain model that protects account balance invariants, uses currency-safe immutable values, and exposes intention-revealing operations.

## Prerequisites
- JDK 21 or later
- Maven 3.9+
- Basic Java and JUnit 5 knowledge

## Run the project
From this directory:

```bash
mvn clean test
```

The project is intentionally framework-free. The production code is under `src/main/java`; JUnit 5 tests are under `src/test/java`.

## Domain requirements
1. An account has a non-blank stable account ID and non-negative opening balance.
2. Deposit and withdrawal amounts must be strictly positive.
3. A withdrawal must not make the balance negative.
4. Callers cannot directly replace the balance.
5. Money carries a currency; arithmetic across different currencies is rejected.
6. Monetary precision is normalized to the currency's standard fraction digits. Excess precision is rejected rather than silently rounded.
7. A rejected operation must leave the account unchanged.

## Implementation map
- `Money`: immutable value object; owns currency-safe addition, subtraction, comparison, equality and scale normalization.
- `BankAccount`: entity-like object; owns account identity and the non-negative balance invariant.
- `InsufficientFundsException`: domain-specific failure for an invalid debit.
- `MoneyTest`: precision, equality and currency compatibility.
- `BankAccountTest`: construction, deposits, withdrawals, invalid inputs and state preservation after failure.

## Design decisions and trade-offs
- `Money` is a Java record because its state is immutable and value-based.
- `BankAccount` is mutable because balance changes over its lifecycle; its fields remain private.
- The account returns an immutable `Money` value, not a mutable balance object.
- Validation happens before assigning the new balance. The operation is therefore all-or-nothing within this single-threaded object.
- The object is explicitly not thread-safe. A database-backed account needs transaction isolation/locking or conditional updates, durable ledger entries, authorization, audit history and idempotency.
- This lab is a domain-model exercise, not a production banking ledger.

## Acceptance criteria
- Reject blank IDs, null balances, negative opening balances.
- Reject null, zero, negative and wrong-currency deposit/withdrawal amounts.
- Reject withdrawal when funds are insufficient.
- Permit a withdrawal that reduces the balance exactly to zero.
- Verify exact decimal results and currency-aware equality.
- Verify failed operations do not change the balance.
- All tests pass with `mvn clean test`.

## Suggested extensions
1. Add an immutable transaction record with transaction ID, type, amount and timestamp.
2. Add transfer between two accounts. Define how to prevent partial transfer and deadlock when locking two accounts.
3. Add idempotency keys so retrying a deposit/withdrawal request cannot apply it twice.
4. Add a repository port and an application service; keep persistence annotations out of the domain model.
5. Add a persistence integration test using a relational database and prove concurrent withdrawals cannot overdraw.
6. Add property-based tests for the invariant: balance is never negative after any accepted sequence of operations.

## Interview discussion
Be prepared to explain why `BigDecimal` is used instead of `double`, why currency belongs in the value object, why a getter is acceptable while a setter is not, why this class is not thread-safe, and why an in-memory invariant does not establish a database-level concurrency guarantee.

## Senior engineering review

See [ENGINEERING-REVIEW.md](ENGINEERING-REVIEW.md) for design invariants, interaction diagrams, test matrix, production trade-offs, and SDE-2/SDE-3 interview extensions.
