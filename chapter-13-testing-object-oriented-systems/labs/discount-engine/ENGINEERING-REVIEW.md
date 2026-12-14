# Engineering Review — Discount Engine

## Testability design
Discount calculation is a deterministic domain operation when policy and input context are explicit. Keep calculation separate from I/O. Define whether discounts apply before/after tax, whether they stack, and how rounding is performed.

## Interaction
```mermaid
sequenceDiagram
    participant App
    participant E as DiscountEngine
    participant P as DiscountPolicy
    App->>E: calculate(order, context)
    E->>P: evaluate eligible discount
    P-->>E: adjustment
    E->>E: validate bounds and calculate total
    E-->>App: priced result
```

## Test matrix
No discount, full discount, maximum cap, invalid/negative rate, overlapping promotions, expired promotion, rounding tie, policy exception, and deterministic evaluation at a supplied instant.

## Senior-level review
Use example-based tests for business rules, property-based tests for arithmetic invariants, contract tests for policies, and mutation testing to assess assertion quality. Avoid over-mocking value objects; mock only true boundaries.

## Interview extensions
Design a promotion rule engine; prevent negative totals; explain test pyramid, mutation testing, and contract testing.
