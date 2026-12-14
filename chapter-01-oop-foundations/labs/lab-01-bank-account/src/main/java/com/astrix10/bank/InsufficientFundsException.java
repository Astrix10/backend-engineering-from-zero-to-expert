package com.astrix10.bank;

/**
 * Signals that an account operation would violate the non-negative balance invariant.
 */
public final class InsufficientFundsException extends RuntimeException {

    /**
     * Creates an exception associated with the account that rejected the debit.
     *
     * @param accountId account identifier for diagnostic context
     */
    public InsufficientFundsException(String accountId) {
        super("Insufficient funds in account " + accountId);
    }
}