# Chapter 01 — Object Collaboration Sequence Diagrams

## Successful withdrawal

~~~mermaid
sequenceDiagram
    actor Client
    participant Account as BankAccount
    participant Money as Money value
    Client->>Account: withdraw(amount)
    Account->>Account: validate non-null and positive
    Account->>Account: validate currency
    Account->>Money: compareTo(amount)
    Money-->>Account: sufficient
    Account->>Money: subtract(amount)
    Money-->>Account: new immutable Money
    Account->>Account: replace balance
    Account-->>Client: return
~~~

## Rejected withdrawal

~~~mermaid
sequenceDiagram
    actor Client
    participant Account as BankAccount
    Client->>Account: withdraw(amount)
    Account->>Account: validate amount and currency
    Account->>Account: compare balance with amount
    Account-->>Client: InsufficientFundsException
    Note over Account: Balance remains unchanged
~~~

## Design observations

- The caller expresses intent; it does not calculate or set the balance.
- BankAccount owns the non-negative balance invariant.
- Money is immutable and owns currency-safe arithmetic.
- Validation occurs before state replacement, so rejected operations do not partially mutate the account.
- This in-memory sequence is not a substitute for a database transaction under concurrent requests.
