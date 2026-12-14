# Bank Account Lab — UML Class Diagram

```mermaid
classDiagram
    class Money {
        <<value object>>
        -BigDecimal amount
        -Currency currency
        +add(Money) Money
        +subtract(Money) Money
        +compareTo(Money) int
    }

    class BankAccount {
        <<entity-like domain object>>
        -String accountId
        -Money balance
        +accountId() String
        +balance() Money
        +deposit(Money) void
        +withdraw(Money) void
    }

    class InsufficientFundsException {
        <<domain exception>>
        +InsufficientFundsException(String)
    }

    BankAccount *-- Money : current balance
    BankAccount ..> InsufficientFundsException : throws
```

## Relationship and ownership notes

- `BankAccount` owns the balance transition and protects the non-negative-balance invariant.
- `Money` is immutable and value-based. Replacing the balance creates a new `Money`; callers cannot mutate the old or current value.
- `BankAccount` composes its current balance value. The account's identity is its account ID, not its current balance.
- `InsufficientFundsException` communicates a domain rejection; it does not mutate account state.

## Deliberate omissions

This diagram does not include a repository, transaction manager, ledger, authentication, or payment gateway. Those concerns belong to a larger application/persistence design and should not be implied by this in-memory learning lab.
