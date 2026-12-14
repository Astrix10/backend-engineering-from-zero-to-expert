package com.astrix10.chapter05;
import java.math.BigDecimal;
import java.util.Objects;
/** Calculates shipping through a replaceable pricing policy (open for extension). */
public final class ShippingQuoteService {
 public interface RatePolicy { BigDecimal quote(BigDecimal weightKg, String destinationZone); }
 private final RatePolicy policy;
 public ShippingQuoteService(RatePolicy policy){this.policy=Objects.requireNonNull(policy);}
 /** Delegates a validated shipment request to the selected policy. */
 public BigDecimal quote(BigDecimal weightKg,String zone){Objects.requireNonNull(weightKg);if(weightKg.signum()<=0)throw new IllegalArgumentException("weight must be positive");if(zone==null||zone.isBlank())throw new IllegalArgumentException("zone required");return policy.quote(weightKg,zone);}
}