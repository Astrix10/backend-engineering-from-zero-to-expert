package com.astrix10.chapter07;
import java.math.BigDecimal;
import java.util.Objects;
/** Adapts a legacy cents-based shipping API to a decimal currency contract. */
public final class ShippingAdapter {
 public interface ShippingPort { long quoteCents(int grams,String postalCode); }
 private final ShippingPort legacy;
 /** Wraps the legacy dependency. */ public ShippingAdapter(ShippingPort legacy){this.legacy=Objects.requireNonNull(legacy);}
 /** Converts kilograms and a postal code to a decimal amount, validating the boundary. */
 public BigDecimal quote(BigDecimal kilograms,String postalCode){Objects.requireNonNull(kilograms);if(kilograms.signum()<=0)throw new IllegalArgumentException("weight must be positive");if(postalCode==null||postalCode.isBlank())throw new IllegalArgumentException("postalCode required");int grams=kilograms.multiply(new BigDecimal("1000")).intValueExact();return BigDecimal.valueOf(legacy.quoteCents(grams,postalCode),2);}
}