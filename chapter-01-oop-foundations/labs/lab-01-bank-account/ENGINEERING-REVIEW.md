# Engineering Review — Bank Account

## Problem and invariants
Model a monetary account without exposing mutable balance state. The balance must never become negative; deposits and withdrawals must be positive; currency must match; and arithmetic must preserve currency precision. A failed operation must leave the account unchanged.

## Object responsibilities
- `Money`: immutable amount/currency value; equality includes currency.
- `BankAccount`: owns balance and enforces account invariants.
- `InsufficientFundsException`: communicates a domain failure distinctly from malformed input.

## Interaction
```mermaid
sequenceDiagram
    participant C as Client
    participant A as BankAccount
    participant M as Money
    C->>A: withdraw(amount)
    A->>M: validate currency/amount
    A->>A: verify sufficient balance
    alt valid withdrawal
      A->>A: replace balance with balance - amount
      A-->>C: success
    else invalid
      A-->>C: domain exception; balance unchanged
    end
```

## Test matrix
- Zero/negative deposit and withdrawal; currency mismatch; exact-balance withdrawal; insufficient funds; decimal precision; immutable value equality.
- Assert state remains unchanged after every rejected operation.
- Add property-based tests: for valid deposits/withdrawals, balance equals opening balance + deposits − withdrawals.

## Senior-level review
The in-memory object is not a ledger. Concurrent requests require serialization at the account boundary; multiple application instances require a database transaction with row locking or optimistic versioning. A real financial system also needs immutable journal entries, idempotency keys, audit history, authorization, reconciliation, and explicit rounding policy. Never use floating-point values for money.

## Interview extensions
Design transfer between two accounts without partial debit; explain lock ordering to avoid deadlock; make commands idempotent; model double-entry postings; compare pessimistic and optimistic concurrency.
