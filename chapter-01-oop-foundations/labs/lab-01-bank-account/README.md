# Lab 01 — Bank Account Domain Object

## Objective
Implement a BankAccount that protects its invariants and exposes intention-revealing operations.

## Requirements
1. An account has a non-blank account ID and non-negative opening balance.
2. Deposit and withdrawal amounts must be strictly positive.
3. A withdrawal must not make the balance negative.
4. Balance cannot be directly mutable by callers.
5. Use BigDecimal for money.
6. Add JUnit 5 tests for successful operations and rejected inputs.

## Suggested API
    public final class BankAccount {
        public BankAccount(String accountId, BigDecimal openingBalance) { }
        public String getAccountId() { }
        public BigDecimal getBalance() { }
        public void deposit(BigDecimal amount) { }
        public void withdraw(BigDecimal amount) { }
    }

## Acceptance criteria
- Reject blank IDs, null balances, and negative opening balances.
- Reject zero, negative, or null deposit/withdrawal amounts.
- Reject withdrawals when funds are insufficient.
- Valid operations produce the exact expected decimal balance.
- Tests assert observable behavior, not private fields.

## Extension
Add transfer. Define behavior for invalid destination and insufficient funds. Ensure no partial transfer in this single-process exercise; discuss what coordination is needed for concurrent persisted accounts.
