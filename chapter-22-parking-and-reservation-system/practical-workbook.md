# Chapter 22 — Practical Workbook: Parking and Reservation System

## Case study
Model a parking facility with multiple spot types, vehicle compatibility, entry/exit and fee calculation.

## Implementation tasks
Clarify allocation strategy, reservation versus walk-in, capacity, lost ticket, overstay, pricing windows and concurrent entry. Implement spot allocation policy, ticket lifecycle and payment boundary. Test last-spot contention and invalid transitions.

## UML and behavioral model
Entities: ParkingLot, ParkingFloor, ParkingSpot, Vehicle, Ticket; value objects: TicketId, Money, TimeWindow. Sequence entry allocation and exit fee settlement; state diagram ticket lifecycle.

## Acceptance criteria
No spot is double-allocated; vehicle compatibility and pricing are explicit; ticket transitions are valid; time-based fees are deterministic; concurrency boundary is documented.

## Required engineering deliverables
- Java 21+ implementation with Javadoc on public APIs and non-obvious invariants.
- JUnit 5 tests for success, boundary, invalid input and failure behavior.
- A design note with assumptions, alternatives, complexity and trade-offs.
- A runnable Maven build where the chapter is implementation-oriented.
- A short interview walkthrough that explains the design from requirements to tests.

## Review prompts
1. Which invariants must always hold, and who owns them?
2. What happens when a dependency fails or a request is duplicated?
3. What changes when the component becomes concurrent or persistent?
4. Which abstraction is essential, and which would be premature?
5. How would you test the most dangerous edge case deterministically?