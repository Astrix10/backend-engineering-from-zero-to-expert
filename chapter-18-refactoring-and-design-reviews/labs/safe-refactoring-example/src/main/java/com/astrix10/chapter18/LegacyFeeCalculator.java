package com.astrix10.chapter18;
import java.math.BigDecimal; import java.util.Objects;
/** Refactored fee calculator with named rules and explicit input validation. */
public final class LegacyFeeCalculator {
 /** Calculates a fee as a percentage of a non-negative transaction amount. */
 public BigDecimal fee(BigDecimal amount,BigDecimal rate){Objects.requireNonNull(amount);Objects.requireNonNull(rate);if(amount.signum()<0)throw new IllegalArgumentException("amount cannot be negative");if(rate.signum()<0||rate.compareTo(BigDecimal.ONE)>0)throw new IllegalArgumentException("rate must be between zero and one");return amount.multiply(rate).setScale(2,java.math.RoundingMode.HALF_UP);}
}