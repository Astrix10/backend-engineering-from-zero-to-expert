# Engineering Review — Inventory Reservation

## Invariants
Available stock must never become negative. A reservation succeeds only if enough stock remains. A failed reservation must not mutate stock. The critical check-and-decrement operation must be atomic.

## Contention flow
```mermaid
sequenceDiagram
    participant W1 as Worker A
    participant I as Inventory
    participant W2 as Worker B
    par competing requests
      W1->>I: reserve(qty)
      I->>I: atomic compare-and-set
    and
      W2->>I: reserve(qty)
      I->>I: retry against latest stock
    end
    I-->>W1: success or insufficient stock
    I-->>W2: success or insufficient stock
```

## Test matrix
Zero/negative quantity, exact depletion, oversell attempt, high contention, visibility, repeated reservation, cancellation/release, and integer overflow. Assert successful reservations never exceed initial stock.

## Senior-level review
An AtomicInteger solves only one JVM's counter. A real inventory reservation needs durable reservation records, expiry, idempotency, database conditional updates or row locks, and a clear consistency model across warehouses. Do not confuse stock decrement with a reservation lifecycle.

## Interview extensions
Compare synchronized, locks, CAS, and database atomic updates; prevent double release; design reservation TTL and compensation.
