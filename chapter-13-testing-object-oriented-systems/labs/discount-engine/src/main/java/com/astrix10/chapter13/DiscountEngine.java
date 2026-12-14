package com.astrix10.chapter13;
import java.math.BigDecimal; import java.util.Objects;
/** Applies a discount policy while keeping the calculation deterministic and testable. */
public final class DiscountEngine {
 public interface Policy { BigDecimal rateFor(String customerTier); }
 private final Policy policy;
 public DiscountEngine(Policy policy){this.policy=Objects.requireNonNull(policy);}
 /** Returns the discounted amount, rounded to two decimal places using HALF_UP. */
 public BigDecimal apply(BigDecimal subtotal,String tier){Objects.requireNonNull(subtotal);if(subtotal.signum()<0)throw new IllegalArgumentException("subtotal cannot be negative");BigDecimal rate=Objects.requireNonNull(policy.rateFor(tier));if(rate.signum()<0||rate.compareTo(BigDecimal.ONE)>0)throw new IllegalStateException("invalid discount rate");return subtotal.multiply(BigDecimal.ONE.subtract(rate)).setScale(2,java.math.RoundingMode.HALF_UP);}
}