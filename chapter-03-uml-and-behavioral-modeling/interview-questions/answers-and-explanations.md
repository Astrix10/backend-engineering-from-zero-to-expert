# Chapter 03 — UML and Behavioral Modeling: Answers and Explanations

Use diagrams to communicate a design decision, not to decorate documentation. Keep them consistent with requirements, object responsibilities, and failure behavior.

## Level 1 — Fundamentals

### 1. What problem does a UML class diagram solve?
A class diagram describes the static structure of a design: classes, interfaces, attributes, operations, and relationships. It helps review ownership, dependencies, multiplicity, and responsibility boundaries before implementation. It does not by itself explain runtime ordering or concurrency.

### 2. Difference between class diagram and sequence diagram?
A class diagram shows which types exist and how they relate. A sequence diagram shows how runtime participants exchange messages over time for a particular scenario. Use the class diagram to discuss structure and the sequence diagram to validate collaboration and call ordering.

### 3. Explain association, dependency, composition, and generalization.
Association is a structural relationship between objects, often represented by a field or reference. Dependency means one element temporarily uses another, such as a method calling a utility. Composition is strong whole-part ownership where the part's lifecycle is controlled by the whole. Generalization represents inheritance or interface realization. Choose the relationship that matches actual ownership and lifetime, not merely code syntax.

### 4. What does multiplicity represent?
Multiplicity states how many instances may participate in a relationship: 1, 0..1, 0..*, or 1..*. For example, a Library may contain many BookCopies, while each BookCopy belongs to one Library. Multiplicity should reflect domain rules and constraints, not just the current database shape.

### 5. When should you draw a state machine?
Draw one when an object has a meaningful lifecycle with legal and illegal transitions, such as Payment or Booking. It makes states, triggering events, guards, and terminal states explicit. It is especially useful when behavior differs by state or race conditions can cause competing transitions.

### 6. What is the purpose of an activity diagram?
An activity diagram models workflow: actions, decisions, loops, parallel branches, and synchronization. It is useful for business processes and algorithms where control flow matters more than object message order. Use sequence diagrams when participant collaboration and message order are the focus.

## Level 2 — Intermediate

### 7. Why should a class diagram not list every getter and setter?
The goal is to communicate meaningful structure and responsibility, not reproduce source code. Listing trivial accessors adds noise and hides domain operations such as confirm, reserve, or calculateTotal. Include operations that explain behavior, contracts, or collaboration.

### 8. How do you decide whether a relationship is composition or association?
Ask who owns creation, deletion, and lifecycle, and whether the part can meaningfully exist independently. OrderLine is often compositionally owned by Order; Customer and Order are usually associated because both have independent lifecycles. Avoid composition when the supposed part is shared or independently managed.

### 9. How would you model one Book with many physical BookCopies?
Show Book 1 to BookCopy 0..* association, with each copy associated with exactly one Book or edition. BookCopy carries its own barcode, condition, and circulation state; Book contains title-level metadata. If copies are owned by a library branch, show that relationship separately. Clarify whether a copy can move between branches.

### 10. What should a sequence diagram show for an API request?
Show the actor/client, controller or endpoint, application service, domain objects, repositories, and external ports that materially participate. Include request validation, important return values, transaction boundary where relevant, and observable response. Avoid every trivial getter call. The diagram should tell a coherent scenario from trigger to outcome.

### 11. How do you represent alternate and failure flows?
Use UML combined fragments such as alt for mutually exclusive branches, opt for optional behavior, and loop for repetition. Label guards clearly, for example [inventory available] and [payment declined]. Show the resulting response and state changes, not merely a branch label. For complex lifecycles, pair the sequence with a state machine.

### 12. How do guards and events work in a state machine?
An event triggers evaluation of a transition; a guard is a boolean condition that must be true for that transition to fire. An effect may execute as part of the transition. For example, Payment may transition from AUTHORIZED to CAPTURED on CaptureRequested only if the authorization is still valid. Ensure competing transitions and rejected events are defined.

### 13. How do you keep diagrams synchronized with code?
Treat diagrams as design artifacts owned alongside the relevant code and update them in the same change that alters behavior or contracts. Keep diagrams focused on stable, high-value views and link them to use cases or tests. Review drift in code reviews; do not generate enormous diagrams that nobody maintains.

### 14. Why is a happy-path sequence insufficient for concurrent operations?
A happy path omits interleavings, duplicate requests, timeouts, and conflicting state transitions. Two requests can both observe availability before either writes, producing oversell unless the operation is atomic. Add conflict/failure branches and identify the synchronization or transactional boundary. A sequence diagram is not a formal concurrency proof, but it can expose missing decisions.

## Level 3 — Advanced scenarios

### 15. Draw a sequence for order placement involving inventory reservation and payment authorization. Include failure and compensation paths.
A useful sequence is: Client → OrderController → CheckoutApplicationService → OrderRepository/InventoryPort/PaymentPort. Create a pending order, reserve inventory, then authorize payment according to the agreed business sequence; on success, transition the order to confirmed and persist the outcome. If inventory fails, reject without charging. If payment declines, release the reservation and mark payment/order appropriately. If the provider times out ambiguously, query or retry using the same idempotency key rather than assuming failure. Show compensation as a distinct action and state its failure handling.

### 16. Model a payment lifecycle with authorization, capture, refund, and failure states. Which transitions are terminal?
Possible states: CREATED, AUTHORIZATION_PENDING, AUTHORIZED, CAPTURE_PENDING, CAPTURED, VOID_PENDING, VOIDED, REFUND_PENDING, PARTIALLY_REFUNDED, REFUNDED, and FAILED. Events include Authorize, AuthorizationSucceeded, Capture, CaptureSucceeded, Void, Refund, and provider failure. FAILED is terminal only for a definitively failed attempt; a timeout may require an UNKNOWN or RECONCILIATION_REQUIRED state. REFUNDED and VOIDED are usually terminal for that payment operation, while partial refunds may allow further refunds subject to the captured amount.

### 17. A class diagram shows a bidirectional association between every object. What maintainability problems can result?
It creates unnecessary navigation paths, tight coupling, and unclear ownership. Changes in one class can ripple through many others, and object graphs may become hard to serialize, test, or load efficiently. Prefer unidirectional references unless both navigation directions are required by real use cases. Model aggregate roots as controlled access points.

### 18. A sequence diagram has one application service calling 15 repositories. What design smells might this reveal?
It may indicate a large transaction script, missing aggregate boundaries, misplaced domain behavior, or an application service coordinating too many concepts. But repository count alone does not prove bad design; a read/report use case may legitimately query several sources. Check whether the use case has one coherent responsibility, whether invariants are protected, and whether data access can be grouped behind domain-oriented operations.

### 19. Two requests can reserve the same resource. What additional information must the diagram communicate?
Show the read/check and write/claim steps, the transaction or lock boundary, and the conflict outcome for the losing request. Identify the authoritative uniqueness or capacity invariant and how it is enforced. Include retry behavior and idempotency if requests can be repeated. A diagram that only shows “check available → reserve” hides the race.

### 20. How would you model an aggregate boundary and prevent callers bypassing the root?
Show the aggregate root as the public entry point and its owned entities inside the boundary. External participants reference the root by identity and invoke root operations rather than mutating child entities directly. In code, restrict constructors/mutators and expose intention-revealing root methods. Database transaction boundaries should align with the consistency rule the aggregate protects.

### 21. When is an activity diagram more useful than a sequence diagram?
Use an activity diagram when the key question is workflow control: branching, loops, parallel work, or decision logic. Use a sequence diagram when the key question is which participant sends which message and in what order. A checkout workflow may benefit from an activity diagram for business decisions and a sequence diagram for service collaboration.

### 22. Review a UML diagram and identify relationships or multiplicities that contradict written requirements.
Translate each requirement into a structural or behavioral assertion and compare it with the diagram. If a customer can have many orders, multiplicity must allow that; if every order line belongs to one order, ownership and multiplicity should reflect it. Check lifecycle, optionality, uniqueness, and state transitions. Record contradictions explicitly and revise the model before implementation.

## Level 4 — Expert / Staff-level

### 23. How do you use diagrams to align multiple teams without turning them into stale documentation?
Create a small set of diagrams for stable contracts, ownership, and critical workflows. Assign an owner and update them with code changes; use review checklists and link diagrams to tests or API specifications. Separate context-level views from component-level details so each audience sees relevant information. Retire diagrams that no longer influence decisions.

### 24. Which details belong in LLD diagrams versus HLD diagrams?
LLD diagrams describe component internals: classes, interfaces, object ownership, method-level collaboration, state transitions, transaction boundaries, and local concurrency behavior. HLD diagrams describe system boundaries, deployable services, infrastructure, network/data flows, scaling, and cross-system resilience. Some topics, such as an external API boundary, appear at both levels but with different detail.

### 25. How would you model an asynchronous callback-driven workflow while keeping component diagrams readable?
Use a component diagram to show the callback adapter, application service, domain model, repository, and provider boundary. Use a sequence diagram for one callback scenario, including authentication, deduplication, state lookup, transition, persistence, and response. Use a state machine for the lifecycle and an activity diagram only if reconciliation or branching becomes complex. Avoid putting every retry and operational detail into one diagram.

### 26. How do you represent compatibility and versioning concerns in a public API model?
Show the public contract separately from internal domain types and indicate versioned request/response schemas or adapters. Document optional fields, defaults, enum evolution, deprecation, and compatibility behavior for unknown fields. Use separate sequence or component views when old and new clients coexist. Do not let an internal class diagram imply that internal object structure is a public API guarantee.

### 27. How would state modeling expose hidden business rules in a legacy codebase?
Extract observed states from status fields, conditionals, event handlers, and operational procedures. For each state, list allowed commands, guards, side effects, and terminality. Contradictory or missing transitions reveal undocumented rules and invalid states currently tolerated by the code. Validate the state machine with domain experts and production examples before refactoring.

### 28. What is your approach when implementation and UML disagree?
First determine which is authoritative for the current behavior and whether the mismatch is intentional, accidental, or stale documentation. Compare both against requirements and tests. If code is wrong, fix it with regression tests; if the diagram is stale, update it in the same change. Never silently change one to match the other without resolving the requirement.

## Level 5 — Practical exercises: model answers

### 29. Produce class, sequence, and state diagrams for a parking ticket lifecycle.
Candidate classes: ParkingSession, Vehicle, ParkingSpace, RatePolicy, Payment, and Ticket. ParkingSession owns entry time, assigned space, and lifecycle; RatePolicy calculates the fee; Payment records payment outcome. States might be ACTIVE, PAYMENT_DUE, PAID, and CLOSED, with transitions for exit calculation, payment success, and authorized correction. Sequence should show entry, fee calculation, payment, and gate release, including payment failure and duplicate payment handling.

### 30. Model a booking workflow with expiry, payment, cancellation, and concurrent booking attempts.
Use Booking states HELD, PAYMENT_PENDING, CONFIRMED, CANCELLED, EXPIRED, and PAYMENT_RECONCILIATION_REQUIRED as appropriate. Class view should show Booking owning its lifecycle and referencing the resource by identity; sequence view should show atomic hold acquisition, payment request, callback, and compensation. State the invariant that overlapping active bookings cannot claim the same resource. Model expiry and confirmation as competing transitions with an explicit winner rule.

### 31. Design a notification component with channel adapters and delivery states.
Class view: NotificationRequest, Template, PreferencePolicy, NotificationDispatcher, NotificationChannel, and channel adapters. Delivery state may be QUEUED, SENDING, SENT, RETRYABLE_FAILURE, or PERMANENT_FAILURE. Sequence shows preference check, template rendering, channel selection, adapter invocation, and result recording. Keep provider-specific payload mapping in adapters and define idempotency and retry semantics.

### 32. Given a checkout sequence, identify missing responsibilities and rewrite the collaboration model.
Check whether pricing, inventory, payment, order lifecycle, and notification responsibilities are distinct. Ensure the sequence includes authorization, reservation, idempotency, persistence, and failure compensation. Move business decisions out of controllers and provider-specific logic out of the domain. Rewrite the flow with an application service orchestrating domain operations and ports while aggregates enforce their own invariants.

## Diagram review checklist
- Does every diagram answer a specific design question?
- Are multiplicities and ownership consistent with the requirements?
- Are state transitions and failure outcomes explicit?
- Are transaction and concurrency boundaries visible where correctness depends on them?
- Does the diagram stay at the requested LLD level?
