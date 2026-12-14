package com.astrix10.bank;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Currency;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BankAccountTest {
    private static final Currency INR = Currency.getInstance("INR");
    private BankAccount account;

    private static Money inr(String amount) {
        return new Money(new BigDecimal(amount), INR);
    }

    @BeforeEach
    void setUp() {
        account = new BankAccount("ACC-1001", inr("100.00"));
    }

    @Test
    void depositIncreasesBalance() {
        account.deposit(inr("25.50"));
        assertEquals(inr("125.50"), account.balance());
    }

    @Test
    void withdrawalDecreasesBalance() {
        account.withdraw(inr("30.25"));
        assertEquals(inr("69.75"), account.balance());
    }

    @Test
    void rejectsWithdrawalBeyondAvailableFundsWithoutChangingBalance() {
        assertThrows(InsufficientFundsException.class,
                () -> account.withdraw(inr("100.01")));
        assertEquals(inr("100.00"), account.balance());
    }

    @Test
    void rejectsNullAndNonPositiveAmounts() {
        assertThrows(NullPointerException.class, () -> account.deposit(null));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(inr("0.00")));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(inr("-1.00")));
        assertEquals(inr("100.00"), account.balance());
    }

    @Test
    void rejectsInvalidAccountConstruction() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankAccount(" ", inr("10.00")));
        assertThrows(IllegalArgumentException.class,
                () -> new BankAccount("ACC-2", inr("-0.01")));
        assertThrows(NullPointerException.class,
                () -> new BankAccount("ACC-3", null));
    }

    @Test
    void rejectsCurrencyMismatchWithoutChangingBalance() {
        Money dollars = new Money(new BigDecimal("1.00"), Currency.getInstance("USD"));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(dollars));
        assertEquals(inr("100.00"), account.balance());
    }

    @Test
    void exactDebitToZeroIsAllowed() {
        account.withdraw(inr("100.00"));
        assertEquals(inr("0.00"), account.balance());
    }
}