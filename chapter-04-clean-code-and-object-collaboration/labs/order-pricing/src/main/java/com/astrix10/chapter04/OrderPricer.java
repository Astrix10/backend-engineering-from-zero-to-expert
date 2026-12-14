package com.astrix10.chapter04;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
/** Calculates an order total by delegating each line's arithmetic to a focused value. */
public final class OrderPricer {
 public record Line(String sku,int quantity,BigDecimal unitPrice){
  public Line{if(sku==null||sku.isBlank())throw new IllegalArgumentException("sku required");if(quantity<1)throw new IllegalArgumentException("quantity must be positive");Objects.requireNonNull(unitPrice);if(unitPrice.signum()<0)throw new IllegalArgumentException("negative price");}
  /** Returns the extended line amount. */ public BigDecimal total(){return unitPrice.multiply(BigDecimal.valueOf(quantity));}
 }
 /** Returns the sum of all validated line totals. */
 public BigDecimal total(List<Line> lines){Objects.requireNonNull(lines);return lines.stream().map(Line::total).reduce(BigDecimal.ZERO,BigDecimal::add);}
}