# Chapter 22 — Parking and Reservation System

## Problem statement
Model a facility with capacity-constrained resources, availability search, time-bounded reservations, check-in/check-out, cancellation, pricing, and concurrent booking attempts.

## Requirements and assumptions
Clarify resource types, allocation rules, reservation interval, grace period, overbooking policy, pricing, cancellation/refund, walk-ins, and whether resources are interchangeable. Distinguish a reservation from actual occupancy.

## Domain model
- Facility: owns configuration and resource inventory.
- ParkingSpot/ReservableResource: identity, type, capabilities, operational status.
- Reservation: lifecycle and time interval.
- ReservationHold: temporary allocation with expiry.
- Customer: identity/reference.
- PricingPolicy: calculates price for interval and resource class.
- AllocationPolicy: selects eligible resource.
- AvailabilityQuery: read model, not a guarantee of future availability.

## Invariants
- A resource cannot have overlapping confirmed reservations when exclusive allocation is required.
- Reservation interval has start < end.
- Hold expiry and confirmation are explicit.
- Cancellation is allowed only in defined states/windows.
- Check-in cannot occur outside permitted window.
- Occupancy is tracked separately from future booking.

## Concurrency and persistence
Availability search is advisory. Confirmation must atomically claim capacity. For relational storage, use exclusion constraints where supported, unique slot constraints, or transaction/locking strategy. Optimistic conflict handling is acceptable if collisions are retried/rejected. Expired holds need cleanup plus confirmation-time validation.

## State model
HELD → CONFIRMED → CHECKED_IN → COMPLETED; alternate transitions include EXPIRED, CANCELLED, NO_SHOW. Define idempotent command behavior and audit transitions.

## Lab / acceptance criteria
Implement reserve, confirm, cancel, check-in, and checkout. Add concurrent tests proving no double booking, expiry tests with injected Clock, pricing policy tests, and persistence integration tests. Explain why checking availability before insert is insufficient.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [parking-allocation Maven project](labs/parking-allocation/README.md) — Java 21+ source and JUnit 5 tests.
