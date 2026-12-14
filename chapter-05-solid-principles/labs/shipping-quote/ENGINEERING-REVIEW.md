# Engineering Review — Shipping Quote

## Design intent
The application service depends on a shipping-rate abstraction, not a concrete carrier. New carrier algorithms should be added without editing stable orchestration code. The contract must define units, currency, supported destinations, and failure semantics.

## Interaction
```mermaid
sequenceDiagram
    participant C as Caller
    participant S as ShippingQuoteService
    participant P as RatePolicy
    C->>S: quote(shipment)
    S->>S: validate shipment
    S->>P: calculate(shipment)
    P-->>S: quote or domain failure
    S-->>C: quote
```

## Test matrix
Policy delegation, unsupported destination, invalid weight/dimensions, boundary weights, policy failure, and contract tests for every implementation.

## Senior-level review
LSP requires implementations to honor the same preconditions/postconditions. Avoid a generic interface whose implementations silently reject most inputs. Introduce capability discovery or explicit supported-service results when carriers differ. Remote carrier calls need timeout, bounded retry, circuit breaker, and observability.

## Interview extensions
Add carrier selection by cost/ETA; explain OCP without over-abstraction; test substitutability and failure isolation.
