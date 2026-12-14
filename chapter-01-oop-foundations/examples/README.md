# Examples — OOP Foundations

## Polymorphism through a policy

    interface ShippingCostPolicy {
        BigDecimal calculate(BigDecimal orderValue);
    }

    final class StandardShipping implements ShippingCostPolicy {
        public BigDecimal calculate(BigDecimal orderValue) {
            return new BigDecimal("50.00");
        }
    }

    final class FreeShippingThreshold implements ShippingCostPolicy {
        private final BigDecimal threshold;
        private final BigDecimal standardCost;
        FreeShippingThreshold(BigDecimal threshold, BigDecimal standardCost) {
            this.threshold = threshold;
            this.standardCost = standardCost;
        }
        public BigDecimal calculate(BigDecimal orderValue) {
            return orderValue.compareTo(threshold) >= 0 ? BigDecimal.ZERO : standardCost;
        }
    }

    final class ShippingService {
        private final ShippingCostPolicy policy;
        ShippingService(ShippingCostPolicy policy) { this.policy = policy; }
        BigDecimal quote(BigDecimal orderValue) { return policy.calculate(orderValue); }
    }

The service composes a policy rather than branching on each shipping type. In a real application, validate constructor inputs and define currency/rounding rules. Experiment by adding a percentage policy and testing values below, equal to, and above a threshold.
