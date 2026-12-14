package com.astrix10.bank;

import java.util.Objects;

/**
 * Mutable in-memory bank account that protects its balance invariant.
 *
 * <p>This class is intentionally not thread-safe and is not a financial ledger.
 * A persisted account requires transactional concurrency control, authorization,
 * audit history, idempotency, and durable accounting records.</p>
 */
public final class BankAccount {

    private final String accountId;
    private Money balance;

    /**
     * Creates an account with a non-negative opening balance.
     *
     * @param accountId stable, non-blank account identifier
     * @param openingBalance non-negative opening balance
     */
    public BankAccount(String accountId, Money openingBalance) {
        if (accountId == null || accountId.isBlank()) {
            throw new IllegalArgumentException("accountId must not be blank");
        }
        this.accountId = accountId;
        this.balance = Objects.requireNonNull(openingBalance, "openingBalance");
        if (balance.amount().signum() < 0) {
            throw new IllegalArgumentException("openingBalance must not be negative");
        }
    }

    /** Returns the stable account identifier. */
    public String accountId() { return accountId; }

    /** Returns the current immutable balance value. */
    public Money balance() { return balance; }

    /** Credits a strictly positive amount in the account currency. */
    public void deposit(Money amount) {
        requirePositive(amount);
        balance = balance.add(amount);
    }

    /** Debits a strictly positive amount when sufficient funds are available. */
    public void withdraw(Money amount) {
        requirePositive(amount);
        if (balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException(accountId);
        }
        balance = balance.subtract(amount);
    }

    private void requirePositive(Money amount) {
        Objects.requireNonNull(amount, "amount");
        if (!balance.currency().equals(amount.currency())) {
            throw new IllegalArgumentException("Amount currency must match account currency");
        }
        if (amount.amount().signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
    }
}