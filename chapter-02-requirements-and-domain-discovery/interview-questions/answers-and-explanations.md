# Chapter 02 — Requirements and Domain Discovery: Answers and Explanations

These answers follow the chapter's requirements-first approach. Distinguish confirmed facts from assumptions, and turn important behavior into testable acceptance criteria.

## Level 1 — Fundamentals

### 1. Functional requirement versus quality attribute versus constraint?
A functional requirement describes behavior the system must provide, such as “a member can renew an eligible loan.” A quality attribute describes how well it must work, such as search latency or availability. A constraint restricts the solution space, such as using Java, PostgreSQL, or an existing payment provider. Keep them separate because they lead to different design and validation work.

### 2. What is an actor? How is an actor different from a user?
An actor is any role or external system that interacts with the component. A user is a human identity; actors can also be payment gateways, schedulers, administrators, or another service. One person may act in different roles, and one actor role may be performed by many users.

### 3. What is a use case? What details should it contain?
A use case describes a goal-oriented interaction that delivers value to an actor. Capture trigger, preconditions, main success flow, alternate flows, failure outcomes, postconditions, and relevant business rules. For example, “Reserve a room” should describe availability checks, confirmation, conflict behavior, and the resulting reservation state.

### 4. What is a business rule? Give an example from booking or payments.
A business rule is a domain policy that governs valid decisions or state changes. Example: “A confirmed booking cannot be cancelled after the check-in cutoff.” It should be expressed precisely, assigned an owner, and tested independently of UI wording. Do not confuse a business rule with a technical implementation choice.

### 5. Define an invariant and explain where it should be enforced.
An invariant is a condition that must remain true for every valid domain state, such as wallet balance not becoming negative. Enforce it at the narrowest authoritative boundary that can guarantee correctness, typically in domain behavior and, where appropriate, a database constraint or transaction. UI validation is helpful feedback but cannot be the only enforcement because callers can bypass it.

### 6. Entity versus value object: how do you decide?
An entity has identity and continuity through change, such as a Booking with bookingId. A value object is defined by its attributes, such as a DateRange or Money. Ask whether two instances with identical attributes are interchangeable and whether the concept needs a stable identity. The domain meaning, not the database schema, determines the choice.

### 7. Why create a domain glossary?
A glossary gives stakeholders and engineers consistent meanings for important terms. It exposes ambiguous words such as “active,” “available,” or “completed,” which often hide different rules. Include definitions, examples, synonyms to avoid, and the owning business context; update it when the model changes.

### 8. Difference between a precondition and a postcondition?
A precondition must be true before an operation starts, such as the caller being authorized and the booking being in HELD state. A postcondition describes what must be true after successful completion, such as the booking being CONFIRMED and a confirmation reference existing. Also define failure postconditions so callers know whether state changed when an operation fails.

## Level 2 — Intermediate

### 9. A prompt says “design a library system.” What are your first clarifying questions?
Clarify scope and actors first: lending only or also acquisition, fines, reservations, and digital resources? Ask about catalog versus physical copies, loan eligibility, loan duration, renewals, holds, overdue rules, and staff overrides. Then clarify concurrency, identity, audit requirements, and expected scale only as needed for the component. Prioritize questions that change the domain model or invariants.

### 10. Why model Book and BookCopy separately?
Book represents a bibliographic title or edition; BookCopy represents an individually borrowable physical item with barcode, condition, and availability. A library can own multiple copies of one title, each with a distinct loan lifecycle. Combining them makes it difficult to represent one copy being loaned while another remains available.

### 11. How do you identify aggregate boundaries?
Start from invariants that must be consistent within one business operation. Group objects that must change atomically to preserve those invariants, and reference other aggregates by identity. Avoid large aggregates that force unrelated updates to serialize. Validate boundaries against actual use cases, transaction needs, contention, and lifecycle ownership.

### 12. Domain service versus application service: what belongs in each?
A domain service expresses domain logic that does not naturally belong to one entity or value object, such as a rule comparing multiple domain concepts. An application service coordinates a use case: load aggregates, invoke domain behavior, manage transaction boundaries, and call external ports. Keep HTTP, ORM, and provider-specific code in adapters rather than domain services.

### 13. How do you turn “fast search” into a testable quality requirement?
Ask for a measurable target and workload: for example, p95 response time under a specified query mix and concurrency, with a defined dataset and environment. Clarify whether the target includes network and downstream latency. State the measurement window and acceptable error rate. “Fast” without a metric is not testable.

### 14. What is an alternate flow? Give three failure flows for booking.
An alternate flow is a valid variation from the main success path; a failure flow ends or interrupts the use case without achieving its goal. Booking failures include resource already taken, payment authorization declined, and caller not authorized. Define the resulting state and side effects for each, including whether a hold is released and whether retry is safe.

### 15. How do you record assumptions when the interviewer cannot answer every question?
Write each assumption explicitly, explain why it is reasonable, and identify the design decision it affects. Mark uncertainty and choose a conservative behavior that protects important invariants. Keep assumptions separate from confirmed requirements and revisit high-risk ones before finalizing the model.

### 16. How do you avoid turning every noun into a class?
Treat nouns as candidate concepts, not automatic objects. Ask whether the concept has identity, lifecycle, behavior, invariants, or independent meaning. Some nouns are attributes, labels, events, external actors, or merely report terminology. Model only concepts that improve clarity and enforceability.

### 17. How do you identify invariants from natural language?
Look for words such as “must,” “cannot,” “only if,” “at most,” “exactly once,” and “never.” Translate them into predicates over state and operations. For example, “a seat cannot be assigned to two active bookings” becomes a uniqueness invariant over active assignments. Ask when the rule applies and what happens under simultaneous operations.

## Level 3 — Advanced scenarios

### 18. Two users request the final available seat simultaneously. Which requirements and invariants must be clarified?
Clarify whether first successful commit wins, whether there is a temporary hold, hold duration, and whether payment occurs before or after confirmation. The invariant is that no seat has more than one active confirmed allocation, and available capacity never becomes negative. Define conflict response, retry semantics, and whether users see a waitlist option. Implementation must enforce the rule atomically; a prior availability read is not a reservation.

### 19. A customer submits the same payment request twice after a timeout. What should the functional contract say?
Define an idempotency key scope, retention period, and behavior for same key/same payload versus same key/different payload. Repeated requests with the same key should return the original logical result rather than create another charge. Clarify pending outcomes and how clients query status. The contract must also define what happens if the provider succeeds but the response is lost.

### 20. A booking expires while a payment callback is being processed. What domain questions must be answered?
Define the authoritative ordering rule: does a valid authorization received before expiry permit confirmation, or must confirmation commit before the deadline? Clarify callback timestamp trust, processing delay, payment void/refund behavior, and whether expiry can be reversed. Model competing transitions and ensure only one legal terminal outcome wins. Do not leave this to incidental thread timing.

### 21. A user can cancel an order. What lifecycle, authorization, payment, inventory, and timing questions matter?
Clarify which states are cancellable, who may cancel, cutoff times, partial cancellation, and whether cancellation requires a reason. Define payment consequences (void, refund, partial refund), inventory restocking, shipment handoff, and duplicate cancellation behavior. Specify whether cancellation is synchronous or accepted for later processing, and what state the caller sees while compensation is pending.

### 22. A system has conflicting definitions of “active customer” across teams. How would you discover and resolve the domain language?
Collect concrete examples and decision rules from each team rather than debating labels. One context may mean “has a current subscription,” another “logged in during 30 days,” and another “not suspended.” Record context-specific definitions in the glossary and avoid a misleading global boolean. Agree on ownership and explicit translation at boundaries where data is shared.

### 23. How do you decide whether a rule belongs in a database constraint, domain object, application service, or more than one place?
Put the rule where it can be expressed and enforced authoritatively. Domain objects protect state transitions and business meaning; database constraints protect persisted integrity against races and alternate writers; application services coordinate checks involving repositories or external systems. Some rules need layered enforcement—for example, domain validation plus a unique database constraint—because pre-checks alone race. Avoid duplicating inconsistent business logic.

### 24. A design duplicates validation across controllers and services. How would you consolidate rules without hiding boundary validation?
Keep transport validation in controllers for malformed requests and clear client errors, but centralize business invariants in domain/application boundaries. A service must remain safe when invoked from a queue, batch job, or another controller. Share reusable value-object parsing and validation where semantics match, but do not couple the domain to HTTP annotations.

## Level 4 — Expert / Staff-level

### 25. How do you discover domain boundaries in a legacy system where a concept has different meanings across business units?
Map workflows, decision ownership, data changes, and terminology by business context. Compare examples and identify where rules diverge despite shared names. Define bounded contexts with explicit models and translation contracts rather than forcing one universal entity. Introduce boundaries incrementally around high-change or high-risk workflows and measure whether duplicated logic and coordination costs decline.

### 26. How would you prioritize clarifying questions when interview time is limited?
Prioritize questions that can change core entities, lifecycle, invariants, consistency, or failure behavior. Next clarify external actors and quality targets that constrain the design. Defer cosmetic fields and low-impact edge cases until the core model is stable. State assumptions for unanswered details and explain which decisions would change if the assumption is false.

### 27. How do you distinguish a business invariant from an implementation limitation?
A business invariant is a rule the business requires regardless of technology, such as “one active booking per seat.” An implementation limitation is a current constraint, such as “the legacy API cannot process more than 100 items.” Ask whether the rule would remain if the technology changed. Record both, but do not accidentally encode temporary limitations as permanent domain truth.

### 28. How would you evolve a domain glossary and model when two teams disagree on terminology?
Use examples, workflows, and decisions to establish what each team actually means. Preserve distinct terms when meanings differ; define a canonical term only where semantics truly align. Assign ownership, version the shared language where needed, and create translation mappings at integration boundaries. Resolve disagreement through domain outcomes and data contracts, not naming preference alone.

### 29. How do you capture requirements involving callbacks, retries, and human intervention without drifting into full HLD?
Describe the component contract: callback identity, authentication, accepted states, duplicate handling, retryable versus terminal errors, and resulting domain transitions. Specify operator actions, audit information, and manual resolution outcomes. Keep discussion at the boundary and lifecycle level; defer deployment topology, global messaging architecture, and cross-system capacity planning to HLD.

### 30. How would you validate that the model covers important failure modes before implementation?
Walk each use case through success, validation failure, authorization failure, dependency failure, timeout, duplicate request, concurrency conflict, and recovery. For every path, state the resulting state, side effects, and retry safety. Use state-transition tables, acceptance criteria, and scenario-based tests. Review high-impact assumptions with domain experts before coding.

## Level 5 — Case exercises: model answers

### 31. Discover requirements for a meeting-room booking component.
Actors: employee, facilities administrator, calendar integration. Use cases: search availability, hold room, confirm booking, modify, cancel, and administer room capacity. Invariants: no overlapping confirmed bookings for the same room; only authorized users modify a booking; a hold expires; capacity and equipment constraints are respected. Open questions: recurring bookings, time zones, buffers, approval rules, and external calendar conflicts. Acceptance criteria should cover simultaneous booking, expiry, cancellation, and daylight-saving boundaries.

### 32. Discover requirements for a wallet transfer component.
Actors: wallet owner, compliance/risk service, transfer provider, support operator. Use cases: initiate, authorize, execute, query status, cancel where permitted, and investigate. Invariants: no unauthorized debit; debit and credit are balanced according to the product's transfer semantics; duplicate client requests do not duplicate transfers; terminal outcomes cannot be silently rewritten. Clarify limits, fees, currency, holds, insufficient funds, reversals, timeout ambiguity, and audit retention. Acceptance criteria must include concurrent withdrawals and provider success with lost response.

### 33. Discover requirements for ecommerce cart and checkout.
Separate cart editing, price calculation, inventory reservation, payment authorization, and order confirmation as distinct responsibilities. Clarify whether prices are locked, when stock is reserved, how coupons stack, whether partial fulfillment is allowed, and how failed payment affects the cart and reservation. Invariants include valid quantities, deterministic pricing rules, and no overselling. Define idempotency, expiry, cancellation, and customer-visible states.

### 34. Review a requirement set and identify ambiguous terms, contradictory rules, and missing postconditions.
Underline vague terms such as “quickly,” “active,” “available,” and “immediately,” then ask for measurable or contextual definitions. Look for contradictions such as “a booking is confirmed immediately” and “payment must be authorized first.” For every operation, add success and failure postconditions, including persisted state and external side effects. Record assumptions and convert resolved rules into acceptance tests.

## Interview answer quality checklist
A strong answer identifies actors, goals, rules, invariants, state outcomes, and failure behavior. A senior answer also distinguishes contexts, assumptions, business truth from technical constraints, and requirements from implementation choices.
