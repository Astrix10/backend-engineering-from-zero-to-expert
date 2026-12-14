# Practical Implementation Lab — UML and Behavioral Modeling

## Case study
Reservation lifecycle: REQUESTED, CONFIRMED, CHECKED_IN, COMPLETED, CANCELLED and EXPIRED. Write transition tables and scenarios before diagrams. Model Reservation, ReservationId, TimeWindow, AvailabilityPort and ReservationPolicy. Decide whether rescheduling mutates a reservation or cancels and replaces it; explain audit and consistency trade-offs.

## Engineering tasks
1. Record the assumptions, actors, commands, queries and business rules relevant to the case.
2. Define the core domain types and their invariants before implementing orchestration.
3. Implement the smallest useful Java 21+ model; keep infrastructure behind interfaces.
4. Add JUnit 5 tests for success, boundary, invalid input, state conflict and dependency failure.
5. Add a short design note comparing at least two viable alternatives.

## Required artefacts
- Requirements and decision log.
- Java source with Javadoc on public types and non-obvious behavior.
- Unit tests with deterministic time and no network dependency.
- A runnable Maven project or clear integration instructions.
- A concise design-review note covering complexity, coupling, failure handling and future extension.

## Design models
Create a class diagram for ownership and multiplicities, a sequence diagram for confirmation and unavailable-resource rejection, and a state diagram with guards and terminal states. Keep operation names consistent across diagrams, implementation and tests.

## Acceptance criteria
Every diagram has a defined purpose and scope; invalid transitions fail without partial mutation; state names and operations match code; diagrams are traceable to scenarios and requirements.

## Interview walkthrough
Explain the problem, clarify requirements, state invariants, draw the model, walk through one success and one failure path, discuss concurrency/persistence implications, and justify trade-offs.