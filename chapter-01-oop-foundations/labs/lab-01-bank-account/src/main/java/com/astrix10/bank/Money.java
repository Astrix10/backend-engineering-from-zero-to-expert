package com.astrix10.bank;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

/**
 * Immutable monetary value that prevents arithmetic across currencies.
 *
 * <p>The amount is normalized to the currency's standard fraction digits.
 * This example rejects excess precision instead of silently rounding; a real
 * domain may apply a separately specified rounding policy.</p>
 */
public record Money(BigDecimal amount, Currency currency) implements Comparable<Money> {

    /**
     * Creates a normalized monetary value.
     *
     * @param amount decimal amount; must not be null
     * @param currency ISO currency; must not be null
     * @throws IllegalArgumentException when the amount has unsupported precision
     */
    public Money {
        Objects.requireNonNull(amount, "amount");
        Objects.requireNonNull(currency, "currency");
        int scale = currency.getDefaultFractionDigits();
        if (scale < 0) {
            throw new IllegalArgumentException("Currency has no standard fraction-digit definition");
        }
        try {
            amount = amount.setScale(scale, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException(
                    "Amount exceeds the supported precision for " + currency, exception);
        }
    }

    /** Adds another amount denominated in the same currency. */
    public Money add(Money other) {
        requireSameCurrency(other);
        return new Money(amount.add(other.amount), currency);
    }

    /** Subtracts another amount denominated in the same currency. */
    public Money subtract(Money other) {
        requireSameCurrency(other);
        return new Money(amount.subtract(other.amount), currency);
    }

    /** Compares monetary values only when their currencies match. */
    @Override
    public int compareTo(Money other) {
        requireSameCurrency(other);
        return amount.compareTo(other.amount);
    }

    private void requireSameCurrency(Money other) {
        Objects.requireNonNull(other, "other");
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                    "Currency mismatch: " + currency + " versus " + other.currency);
        }
    }
}