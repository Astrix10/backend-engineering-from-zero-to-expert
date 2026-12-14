# Chapter 02 — Requirements Engineering and Domain Discovery

Low-Level Design begins before classes are drawn. In senior product-company interviews, a candidate who starts coding before clarifying business rules often builds a neat solution to the wrong problem.

## 1. Classify requirements

**Functional requirements** describe observable capabilities. Example: a member can borrow an available physical copy if the member is active and has not reached the loan limit. A requirement should be testable; avoid vague verbs such as manage or support without defining behavior.

**Quality attributes** describe how well the capability works: latency, throughput, availability, security, privacy, auditability, accessibility, maintainability, and operability. In LLD, focus on attributes that change an object's contract or component implementation. Whole-system capacity and service topology are HLD concerns.

**Constraints** are imposed boundaries: language/runtime, database, framework, regulatory rules, supported clients, or integration protocols. Separate a genuine constraint from a preference.

## 2. Actors, goals, and use cases

An actor is a role or external system that interacts with the component. A use case is a goal-oriented interaction. Document actor and goal, trigger, preconditions, main success flow, alternate and failure flows, postconditions, business rules, external dependencies, and observable result.

Example — Borrow Copy:
1. Member requests a specific copy.
2. System verifies member exists and is eligible.
3. System verifies copy exists and is available.
4. System checks active-loan limit.
5. System creates a loan and marks the copy borrowed.
6. System returns confirmation.

Alternate flows include unknown member, unknown copy, inactive member, loan limit reached, copy already borrowed, and persistence failure. A production design must also define simultaneous requests for the same copy.

## 3. Discover domain vocabulary

Build a glossary before choosing classes. Similar-sounding words may represent different concepts.

- Book: bibliographic title or work.
- BookCopy: an individual lendable physical copy.
- Member: a person or account allowed to borrow.
- Loan: a borrowing relationship with start and due times.
- Reservation: a request to obtain a copy later; not necessarily the same as a loan.

Putting availability on Book is often wrong when availability belongs to each BookCopy.

## 4. Identify domain building blocks

**Entity:** has identity and lifecycle. Example: Loan identified by LoanId.

**Value object:** defined by values, not identity; usually immutable. Examples: Money, EmailAddress, DateRange, Quantity.

**Aggregate and aggregate root:** an aggregate is a consistency boundary for a cluster of domain objects. The root is the entry point through which external code changes the aggregate. Choose boundaries based on invariants that must be protected together; do not make every object an aggregate.

**Domain service:** represents domain behavior that does not naturally belong to one entity or value object. It should express domain language, not become a dumping ground.

**Application service:** coordinates a use case: load state, invoke domain behavior, persist changes, and return results. It should not become the home for every business rule.

**Policy:** encapsulates a business decision that may vary, such as eligibility, pricing, or loan-period calculation.

These are modeling tools, not mandatory layers or a checklist of classes.

## 5. State invariants explicitly

An invariant is a rule that must always hold at a defined boundary.

Examples:
- a BookCopy cannot have two active loans;
- a loan due date must be after its start time;
- a member cannot exceed the active-loan limit;
- a Money value must have a valid currency and amount;
- a reservation cannot be confirmed after cancellation.

For each invariant ask: which object owns the data; which operation can change it; can it be enforced in memory or does it need a database constraint/transaction; what happens under concurrent requests; and which test proves it?

## 6. Preconditions, postconditions, and contracts

A precondition must be true before an operation. A postcondition describes what is guaranteed after success. A contract must also define failure behavior.

For withdraw(amount):
- preconditions: amount is non-null and positive;
- success postcondition: balance is reduced by amount;
- failure: insufficient funds leaves balance unchanged.

Define whether invalid input, missing records, and business-rule rejection are distinct outcomes. Avoid vague exception behavior.

## 7. Assumptions and open questions

Do not silently invent missing requirements. Record assumptions and identify which need confirmation.

For a booking system ask about time zones, overlapping reservations, cancellation windows, payment timing, expiry, partial capacity, waitlists, and override permissions.

In an interview, time-box clarification. Resolve questions that materially change the model first, state reasonable assumptions for the rest, and proceed.

## 8. Edge-case discovery

Consider null, blank, malformed and out-of-range input; missing and duplicate records; repeated commands and retries; invalid lifecycle transitions; simultaneous updates; partial failures; expired resources; authorization and ownership; clock/time-zone boundaries; rounding and currency; empty collections and maximum sizes.

## 9. Convert requirements into acceptance criteria

Use Given/When/Then to make behavior testable.

Given a member is active and below the loan limit, when they borrow an available copy, then a loan is created and that copy is no longer available.

Given the copy is already borrowed, when another member requests it, then the operation is rejected and no second active loan is created.

Acceptance criteria describe observable behavior, not class structure.

## 10. Product-company interview workflow

1. Restate the problem and confirm scope.
2. Ask the highest-impact clarifying questions.
3. List functional requirements and constraints.
4. State quality attributes relevant to the component.
5. Define domain terms and invariants.
6. Walk through success and failure flows.
7. Identify candidate objects and responsibilities.
8. Validate the model against edge cases before coding.

The objective is not to ask everything; it is to resolve ambiguity that changes the design and make remaining assumptions explicit.
