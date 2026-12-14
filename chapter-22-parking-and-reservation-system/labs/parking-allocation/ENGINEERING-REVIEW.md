# Engineering Review — Parking Allocation

## Domain invariants
A spot can be occupied by at most one active ticket. A vehicle may use only a compatible spot. A release must present the active ticket identity; a stale or forged ticket must not free another vehicle's spot.

## Interaction
```mermaid
sequenceDiagram
    participant D as Driver
    participant P as ParkingLot
    D->>P: park(vehicleType)
    P->>P: select compatible free spot
    P->>P: create unique ticket and occupy spot
    P-->>D: ticket
    D->>P: release(ticket)
    P->>P: verify ticket identity
    P->>P: mark spot free
    P-->>D: receipt
```

## Test matrix
Each vehicle/spot compatibility pair, full lot, no compatible spot, duplicate release, forged ticket, null configuration, duplicate spot identifiers, and concurrent parking at the final free spot.

## Senior-level review
Define deterministic allocation order and fairness. For a database-backed system, reserve a spot atomically with a unique active-occupancy constraint or row lock. Add reservation windows, payment state, overstay, lost-ticket policy, and audit trail as separate concerns rather than overloading the allocation object.

## Interview extensions
Support EV/accessible spots and vehicle dimensions; prevent double allocation across nodes; compare first-fit and best-fit allocation.
