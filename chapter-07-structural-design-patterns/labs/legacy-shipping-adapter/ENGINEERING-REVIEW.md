# Engineering Review — Legacy Shipping Adapter

## Contract boundary
The adapter translates the modern shipping contract into the legacy API's units and representation. Unit conversion and rounding must be explicit; the adapter must not leak legacy types into the application layer.

## Interaction
```mermaid
sequenceDiagram
    participant App as Shipping client
    participant A as ShippingAdapter
    participant L as LegacyShippingApi
    App->>A: quote(weightKg, currencyAmount)
    A->>A: convert kg to grams; amount to minor units
    A->>L: legacyQuote(grams, cents)
    L-->>A: legacy response
    A->>A: map response and legacy errors
    A-->>App: modern quote
```

## Test matrix
Exact conversions, fractional units, rounding boundaries, overflow, negative values, legacy timeout/error mapping, and contract compatibility. Verify that conversion is reversible where the domain requires it.

## Senior-level review
Avoid silent precision loss. Use explicit conversion policies and reject unsupported precision. Keep anti-corruption mapping at the boundary. For remote legacy calls, add deadlines, bounded retries only for safe operations, circuit breaking, and correlation IDs.

## Interview extensions
Explain adapter vs facade vs decorator; design a strangler migration; preserve backward compatibility while replacing the legacy provider.
