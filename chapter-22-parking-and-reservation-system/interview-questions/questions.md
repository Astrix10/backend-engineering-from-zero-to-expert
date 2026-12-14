# Chapter 22 — Interview Questions: Parking and Reservation System

## Beginner
1. Identify the main entities and value objects.
2. Why is availability search not a reservation?
3. Differentiate a hold and a confirmed reservation.
4. What reservation states would you model?
5. Why should occupancy differ from reservation?

## Intermediate
6. Design reserve and confirm operations.
7. How do you prevent double booking?
8. How should hold expiration work?
9. How do you model pricing strategies?
10. How do you make cancellation idempotent?

## Advanced
11. Compare pessimistic locking, optimistic locking, and database exclusion constraints.
12. How do you handle overlapping time intervals?
13. How do you handle a payment timeout during reservation confirmation?
14. How do you model no-show and grace periods?
15. How do you keep availability reads scalable and correct enough?

## Expert / Staff
16. Design a multi-facility reservation component with resource types and tenant policies.
17. A facility changes capacity while reservations are active. How do you preserve invariants?
18. How would you handle partial resource failure, such as a spot becoming unavailable?
19. How do you prevent a hot facility from causing lock contention?
20. How do you reconcile physical occupancy with reservation records?

## Scenarios
21. Two users see the last spot available and confirm simultaneously. Walk through the race and resolution.
22. A hold expires while payment authorization is in progress. Define the state machine.
23. A user changes reservation time and the new interval overlaps another booking. Design the operation.
