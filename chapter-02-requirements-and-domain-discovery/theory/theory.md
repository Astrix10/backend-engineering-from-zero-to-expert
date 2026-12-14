# Chapter 02 — Requirements Engineering and Domain Discovery

Low-Level Design begins before classes are drawn. In senior product-company interviews, a candidate who starts coding before clarifying the business rules often builds a neat solution to the wrong problem. This chapter provides a repeatable discovery process.

## 1. Classify the requirements

### Functional requirements
Describe observable capabilities and outcomes. Example: “A member can borrow an available physical copy if the member is active and has not reached the loan limit.”

A functional requirement should be testable. Avoid vague verbs such as manage, support, handle, or process without defining the behavior.

### Quality attributes
Describe how well the capability must work: latency, throughput, availability, security, privacy, auditability, accessibility, maintainability, and operability. In LLD, focus on attributes that change an object's contract or component implementation. Whole-system capacity, region placement, and service topology are HLD concerns.

### Constraints
Constraints are imposed boundaries: language/runtime, database, framework, regulatory rules, supported clients, or integration protocols. Separate a genuine constraint from a preference.

## 2. Identify actors, goals, and use cases

An actor is a role or external system that interacts with the component. A use case is a goal-oriented interaction.

For each use case, document:
- actor and goal;
- trigger;
- preconditions;
- main success flow;
- alternate and failure flows;
- postconditions;
- business rules;
- external dependencies;
- observable result.

Example: Borrow Copy
1. Member requests a specific copy.
2. System verifies member exists and is eligible.
3. System verifies copy exists and is available.
4. System checks active-loan limit.
5. System creates a loan and marks the copy borrowed.
6. System returns the loan confirmation.

Alternate flows include unknown member, unknown copy, inactive member, loan limit reached, copy already borrowed, and persistence failure. A production design must also define what happens when two members request the same copy concurrently.

## 3. Discover domain vocabulary

Build a glossary before choosing classes. Words that sound similar may represent different concepts.

Library example:
- Book: bibliographic title or work.
- BookCopy: an individual lendable physical copy.
- Member: a person or account allowed to borrow.
- Loan: a borrowing relationship with start and due times.
- Reservation: a request to obtain a copy later; not necessarily the same as a loan.

A common modeling defect is putting availability on Book when availability actually belongs to each BookCopy.

## 4. Find entities, value objects, policies, and services

### Entity
An entity has identity and a lifecycle. Its attributes may change without changing which entity it is. Example: Loan identified by LoanId.

### Value object
A value object is defined by its values, not identity. It should usually be immutable. Examples: Money, EmailAddress, DateRange, Quantity.

### Aggregate and aggregate root
An aggregate is a consistency boundary for a cluster of domain objects. The root is the entry point through which external code changes the aggregate. Do not make every object an aggregate. Choose boundaries based on invariants that must be protected together.

### Domain service
A domain service represents domain behavior that does not naturally belong to one entity or value object. It should express domain language and avoid becoming a dumping ground.

### Application service
An application service coordinates a use case: load required state, invoke domain behavior, persist changes, and publish or return results. It should not become the home for every business rule.

### Policy
A policy encapsulates a business decision that may vary, such as eligibility, pricing, or loan-period calculation.

These categories are modeling tools, not mandatory layers or a checklist of classes.

## 5. State invariants explicitly

An invariant is a rule that must always hold at a defined boundary.

Examples:
- a BookCopy cannot have two active loans;
- a loan's due date must be after its start time;
- a member cannot exceed the active-loan limit;
- a Money value must have a valid currency and amount;
- a reservation cannot be confirmed after cancellation.

For each invariant, ask:
1. Which object or aggregate owns the data?
2. Which operation can change it?
3. Can it be enforced in memory, or does it require a database constraint/transaction?
4. What happens under concurrent requests?
5. Which test proves it?

## 6. Preconditions, postconditions, and contracts

A precondition must be true before an operation. A postcondition describes what is guaranteed after successful completion. A contract should also define failure behavior.

For example, withdraw(amount):
- preconditions: amount is non-null and positive; account exists;
- success postcondition: balance is reduced by amount;
- failure: insufficient funds leaves balance unchanged.

Avoid vague exception behavior. Define whether invalid input, missing records, and business-rule rejection are distinct outcomes.

## 7. Assumptions and open questions

Do not silently invent missing requirements. Record assumptions and identify which ones need confirmation.

For a booking system, ask about time zones, overlapping reservations, cancellation windows, payment timing, expiry, partial capacity, waitlists, and who may override a booking.

In an interview, time-box clarification. Ask questions that materially change the model first, state reasonable assumptions for the rest, and proceed.

## 8. Edge-case discovery checklist

Consider:
- null, blank, malformed, and out-of-range input;
- missing and duplicate records;
- repeated commands and retries;
- invalid lifecycle transitions;
- simultaneous updates;
- partial failures between collaborators;
- expired resources;
- authorization and ownership;
- clock/time-zone boundaries;
- rounding and currency;
- empty collections and maximum sizes.

## 9. Convert requirements into acceptance criteria

Use Given/When/Then to make behavior testable.

Given a member is active and below the loan limit, when they borrow an available copy, then a loan is created and that copy is no longer available.

Given the copy is already borrowed, when another member requests it, then the operation is rejected and no second active loan is created.

Acceptance criteria should describe externally observable behavior, not prescribe the class structure prematurely.

## 10. Product-company interview workflow

1. Restate the problem and confirm scope.
2. Ask the highest-impact clarifying questions.
3. List functional requirements and constraints.
4. State quality attributes relevant to the component.
5. Define domain terms and invariants.
6. Walk through success and failure flows.
7. Identify candidate objects and responsibilities.
8. Validate the model against edge cases before coding.

**Common mistake:** treating “requirements gathering” as a long list of questions. The objective is not to ask everything; it is to resolve ambiguity that changes the design and make remaining assumptions explicit.
