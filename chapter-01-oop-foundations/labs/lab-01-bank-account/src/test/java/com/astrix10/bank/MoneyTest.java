package com.astrix10.bank;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Currency;
import org.junit.jupiter.api.Test;

class MoneyTest {
    private static final Currency INR = Currency.getInstance("INR");
    private static final Currency USD = Currency.getInstance("USD");

    @Test
    void normalizesScaleWithoutChangingValue() {
        assertEquals(new BigDecimal("12.00"),
                new Money(new BigDecimal("12"), INR).amount());
    }

    @Test
    void rejectsExcessFractionDigitsInsteadOfRounding() {
        assertThrows(IllegalArgumentException.class,
                () -> new Money(new BigDecimal("1.001"), INR));
    }

    @Test
    void arithmeticRequiresSameCurrency() {
        Money rupees = new Money(new BigDecimal("10.00"), INR);
        Money dollars = new Money(new BigDecimal("10.00"), USD);
        assertThrows(IllegalArgumentException.class, () -> rupees.add(dollars));
        assertThrows(IllegalArgumentException.class, () -> rupees.compareTo(dollars));
    }

    @Test
    void equalityIncludesCurrencyAndNormalizedAmount() {
        assertEquals(new Money(new BigDecimal("10"), INR),
                new Money(new BigDecimal("10.00"), INR));
        assertNotEquals(new Money(new BigDecimal("10"), INR),
                new Money(new BigDecimal("10"), USD));
    }
}