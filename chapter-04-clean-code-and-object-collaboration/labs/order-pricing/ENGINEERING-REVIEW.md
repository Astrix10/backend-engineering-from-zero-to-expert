# Engineering Review — Order Pricing

## Responsibilities and invariants
Pricing orchestration should not own tax, discount, shipping, and currency conversion policies. A line requires a positive quantity and a valid unit price. Totals must use decimal arithmetic and a documented rounding boundary.

## Interaction
```mermaid
sequenceDiagram
    participant O as OrderPricer
    participant L as Line
    participant P as PricingPolicy
    O->>L: validate line data
    O->>P: calculate line/adjustment
    P-->>O: monetary result
    O->>O: aggregate total
```

## Test matrix
Empty order, one/many lines, quantity boundaries, zero price policy, rounding ties, overflow/large values, and policy exceptions. Test each policy independently.

## Senior-level review
Use Money/value objects to prevent mixed-currency arithmetic. Make pricing deterministic by passing an explicit pricing context (currency, customer segment, effective time, tax jurisdiction). Persist a quote snapshot if the accepted price must remain stable. Avoid hidden calls to clocks, databases, or remote services inside calculations.

## Interview extensions
Add promotions with stacking precedence; explain tax rounding per line vs invoice; design a reproducible quote and pricing audit trail.
