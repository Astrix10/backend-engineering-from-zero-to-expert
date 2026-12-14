# Chapter 22 — Answers and Explanations: Parking and Reservation System

### 1. Entities and value objects
Entities include Facility, Resource/Spot, Reservation, and possibly Customer. Value objects include ReservationId, TimeRange, Money, ResourceType, and Location. Model identity and lifecycle explicitly.

### 2. Search versus reservation
Search is a snapshot and can become stale immediately. Only a successful atomic allocation/confirmation establishes ownership. The API should communicate that search results are not guaranteed.

### 3. Hold versus confirmation
A hold temporarily reserves capacity until expiry, often while payment or user confirmation occurs. A confirmed reservation is durable commitment. Hold expiry must be checked during confirmation, not only by a background cleanup job.

### 4. States
A useful model: HELD, CONFIRMED, CHECKED_IN, COMPLETED, CANCELLED, EXPIRED, NO_SHOW. Keep transitions explicit and reject invalid transitions.

### 5. Occupancy versus reservation
A future reservation expresses entitlement; occupancy is physical presence now. Walk-ins, early arrivals, overstays, and no-shows make them diverge. Track actual check-in/out separately.

### 6. Reserve and confirm
Reserve validates interval and policy, atomically claims a resource/slot, and creates an expiring hold. Confirm validates hold ownership and expiry, completes required payment/confirmation, and transitions state. Use idempotency keys for retried commands.

### 7. Prevent double booking
The database must enforce exclusivity atomically. Use exclusion constraints for overlapping ranges where supported, unique slot rows for discrete time slots, or locking/conditional allocation. A prior SELECT availability check is insufficient.

### 8. Hold expiry
Store expiresAt and use injected clock. Confirmation checks expiry transactionally. A cleanup worker releases expired holds, but correctness cannot depend solely on timely cleanup. Cleanup must be idempotent.

### 9. Pricing
Define PricingPolicy strategies based on duration, resource class, time, demand, or customer eligibility. Return Money with currency and breakdown. Persist quoted/accepted price or pricing version so later policy changes do not silently alter confirmed bookings.

### 10. Cancellation idempotency
A repeated cancellation should return the already-cancelled outcome or a stable conflict, not issue duplicate refunds. Persist command identity/refund identity and ensure state transition plus refund intent are coordinated.

### 11. Locking options
Pessimistic locks serialize contenders but can block and deadlock. Optimistic versioning detects conflict at commit and may retry. Exclusion constraints express interval non-overlap directly and are strong where supported. Choose based on database and workload.

### 12. Intervals
Define half-open intervals [start,end) so one reservation ending at 10:00 does not overlap one starting at 10:00. Validate timezone and convert instants consistently. The database constraint should use the same semantics.

### 13. Payment timeout
Treat outcome as unknown, preserve hold or extend it only under explicit policy, and reconcile provider status by idempotency key. Do not release capacity immediately if payment may have succeeded, nor confirm without known payment state. Use a workflow with expiry and compensation.

### 14. No-show and grace
Define check-in opening time, grace duration, and release policy. A scheduled job marks no-show only after the window; check-in and no-show transitions must be race-safe. Communicate consequences and refunds clearly.

### 15. Availability reads
Use indexed queries/read models, cache short-lived results if acceptable, and label results as indicative. Confirmation always rechecks authoritative allocation constraints. Avoid locking every row during search.

### 16. Multi-facility design
Facility owns local configuration and resource inventory; reservation aggregate owns lifecycle. Allocation policy handles compatibility and facility rules. Tenant policy controls pricing/cancellation. Use facility partitioning or scoped locking and explicit timezone/currency.

### 17. Capacity reduction
Do not delete resources with active reservations. Mark unavailable for future allocation, identify conflicts, and run a controlled remediation workflow (relocate, contact, refund) for existing commitments. Capacity changes require authorization and audit.

### 18. Resource failure
Mark resource unavailable and find affected reservations. Apply a replacement policy if equivalent capacity exists; otherwise notify and compensate according to contract. Avoid silently moving a customer to an incompatible resource.

### 19. Hot facility
Partition allocation by zones/resource groups, use slot-level constraints, short transactions, and avoid broad facility locks. Queue requests if strict ordering/fairness is required. Measure contention before sharding.

### 20. Physical reconciliation
Compare reservation/check-in data with gate sensors or manual audits. Model discrepancy events, retain source/time confidence, and require controlled correction rather than overwriting history. Reconciliation is a business workflow.

### 21. Last spot race
Both users may read availability. Both attempt atomic allocation; database constraint/lock allows only one to commit. The loser receives conflict and may search again. Do not rely on application-side check-then-insert.

### 22. Hold expires during payment
Define a state such as PAYMENT_PENDING with an explicit lease/extension policy. Payment callback and expiry worker compete through versioned state transitions. If payment succeeds after expiry, either reacquire capacity or refund/void; never silently confirm unavailable capacity.

### 23. Change interval
Treat change as an atomic reschedule: validate new interval, acquire new allocation, update reservation version, then release old allocation in one transaction where possible. If separate resources/transactions are involved, use a hold-and-confirm workflow. Failed change preserves original reservation.
