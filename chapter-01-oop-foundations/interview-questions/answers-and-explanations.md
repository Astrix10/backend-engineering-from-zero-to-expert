# Chapter 01 — OOP Interview Answers and Explanations

Use these as model answers, not scripts to memorize. In interviews, define the concept, connect it to a backend example, explain the design consequence, and state the trade-off.

## Level 1 — Fundamentals

### 1. What is an object? Explain identity, state, and behavior with an Order example.
An object is a runtime unit that combines identity, state, and behavior. An Order has identity (orderId), state (items, total, status), and behavior (addItem, confirm, cancel). Two orders can contain identical items and totals but remain different orders because their identities differ. Keeping behavior with state helps the object protect rules such as “a shipped order cannot be cancelled.”

### 2. Class versus object; can two objects of the same class have different state?
A class defines the structure and behavior; an object is one runtime instance. Two Order instances can have different IDs, line items, and lifecycle states while sharing the same class implementation. Static members belong to the class; instance fields belong to each object.

### 3. Encapsulation versus abstraction: what problem does each solve?
Encapsulation protects an object's internal state by controlling how it can be changed. Abstraction exposes a useful contract while hiding implementation detail. A BankAccount may expose deposit and withdraw (abstraction) while keeping balance private and rejecting invalid withdrawals (encapsulation). Abstraction manages complexity; encapsulation preserves correctness.

### 4. What is runtime polymorphism in Java? Explain dynamic method dispatch.
Runtime polymorphism occurs when an overridden instance method is selected using the actual object's runtime type, even when the reference has a parent or interface type. For example, PaymentMethod method = new CardPayment(); method.pay() invokes CardPayment.pay(). This lets callers depend on a stable contract while implementations vary. Fields, static methods, private methods, and overloaded method selection do not use this same virtual-dispatch rule.

### 5. Overloading versus overriding; which is resolved at compile time?
Overloading uses the same method name with different parameter lists; the compiler chooses the overload from the declared argument types at compile time. Overriding supplies a subtype implementation of an inherited instance method; runtime dispatch chooses the implementation. Return type alone cannot distinguish overloads. Overriding must respect visibility and cannot widen checked exceptions beyond the parent contract.

### 6. What is the difference between an interface and an abstract class?
An interface defines a capability or contract that unrelated classes can implement; a class can implement multiple interfaces. An abstract class can share state, constructors, protected helpers, and partial implementation, but Java allows only one class inheritance chain. Prefer interfaces for replaceable roles and abstract classes when a genuine shared base lifecycle or invariant exists. Avoid inheritance solely to reuse a few lines.

### 7. Explain association, composition, and inheritance with backend examples.
Association means objects know about or collaborate with one another, such as Order referencing Customer. Composition models strong ownership and lifecycle dependency, such as Order owning its OrderLine instances; an order line normally has no independent lifecycle outside its order. Inheritance models an “is-a” subtype relationship, such as CardPayment being a PaymentMethod. Use composition only when ownership is real, and inheritance only when every subtype can honor the parent contract.

### 8. What is immutability? Does declaring a field final make an object immutable?
An immutable object cannot change its observable state after construction. A final reference cannot be reassigned, but the referenced List may still be mutated. Make fields private, validate constructor inputs, defensively copy mutable inputs, and avoid exposing mutable internals. Immutability simplifies reasoning and safe sharing, at the cost of creating replacement objects for changes.

### 9. What are cohesion and coupling?
Cohesion measures how strongly a module's responsibilities belong together; coupling measures its dependency on other modules. A PricingPolicy that owns discount calculation has higher cohesion than a CheckoutService that also sends emails and writes audit reports. Lower unnecessary coupling makes change and testing easier, but eliminating all dependencies is neither possible nor desirable.

### 10. What is the difference between object identity and value equality?
Identity asks whether two references point to the same object; in Java, a == b tests reference identity. Value equality asks whether objects represent the same value; equals should express that semantic rule. Two Money(100, INR) instances can be value-equal while distinct objects. Entities often use stable identity; value objects usually compare their complete values.

## Level 2 — Intermediate design reasoning

### 11. When would you choose composition over inheritance? Give an example where inheritance creates fragility.
Choose composition when behavior varies independently or a subtype relationship is not guaranteed. A PremiumOrder extending Order to add discount rules can become fragile if Order's assumptions change or subclasses override lifecycle methods inconsistently. Instead, compose Order with a DiscountPolicy. This adds delegation but avoids a deep, tightly coupled hierarchy.

### 12. Why is a public setter for every field often a poor domain API?
Unrestricted setters allow callers to create invalid combinations and bypass lifecycle rules. For example, setStatus(CONFIRMED) could confirm an order without checking inventory or payment. Prefer intention-revealing operations such as confirmAfterPayment or cancel, each enforcing preconditions and invariants. Setters remain reasonable for simple data-transfer objects where domain behavior is intentionally absent.

### 13. Explain Tell, Don't Ask. When can applying it too aggressively make code harder to understand?
Tell, Don't Ask encourages callers to request behavior rather than extract internal data and make decisions elsewhere. Instead of if (account.getBalance() >= amount) account.setBalance(...), call account.withdraw(amount). Applied dogmatically, it can produce excessive tiny methods or move orchestration into entities that should not coordinate infrastructure. Keep domain decisions with domain objects, and workflow orchestration in application services.

### 14. How do you protect an internal collection from external mutation?
Copy mutable input at the boundary and expose an immutable snapshot or read-only view. For example, assign this.items = new ArrayList<>(items) and return List.copyOf(items). An unmodifiable view prevents mutation through that reference but may still reflect internal changes; a defensive copy is a snapshot. Choose based on whether callers need a live view or stable snapshot.

### 15. What is aliasing? Describe a production bug it can cause.
Aliasing occurs when multiple references point to the same mutable object. If a caller passes a list of order lines and the Order stores that reference directly, the caller can later remove a line without invoking Order behavior, invalidating the total. Defensive copying and controlled mutation prevent this class of bug.

### 16. How should equals and hashCode be designed for a value object?
Define equality from all components that determine the value's meaning, and ensure equal objects have equal hash codes. For Money, amount and currency both matter; INR 10 is not equal to USD 10. Use immutable fields and test symmetry, transitivity, consistency, and null behavior. Avoid including derived or mutable fields.

### 17. What risks arise when mutable fields participate in equals/hashCode?
Changing a field used by hashCode after insertion into HashSet or as a HashMap key can make the entry unreachable through normal lookup because it remains in the old bucket. It can also make equality unstable. Prefer immutable keys and value objects. If a mutable entity is keyed by identity, use a stable identity field whose semantics do not change.

### 18. When is an interface useful even if there is only one implementation?
An interface can define a boundary where callers should not depend on a technology or implementation detail, such as PaymentGateway or Clock. It is useful when a real substitution seam exists for tests, infrastructure adapters, or expected variants. The interface should represent a meaningful capability, not be added automatically for every class.

### 19. When is an interface unnecessary abstraction?
It is unnecessary when it only duplicates one concrete class without reducing coupling, enabling meaningful substitution, or clarifying a contract. It can add navigation and indirection while making simple code harder to follow. Introduce it when a boundary or variation justifies it, and refactor later if a real need emerges.

### 20. Explain the difference between an entity and a value object.
An entity has continuity and identity across state changes, such as Customer or Order. A value object is defined by its attributes and is typically immutable, such as Money or Address. Two entities with different IDs are distinct even if their fields match; two value objects with equal attributes are equal. The distinction is domain-specific, not determined by whether a database table exists.

### 21. What is an anemic domain model? Is it always wrong?
An anemic model stores data in objects while business rules live in procedural services. It can be appropriate for straightforward CRUD applications or data-centric integration layers. It becomes problematic when complex invariants are scattered across services and callers can mutate state inconsistently. Choose the simplest model that keeps rules understandable and enforceable.

### 22. How do you decide whether behavior belongs in an entity, domain service, or application service?
Put behavior on an entity when it naturally uses and protects that entity's state. Use a domain service for a domain operation that does not naturally belong to one entity or coordinates domain concepts without infrastructure. Use an application service to orchestrate a use case: load data, invoke domain behavior, persist changes, and manage transaction boundaries. Keep HTTP, database, and messaging concerns outside the domain model.

## Level 3 — Advanced / SDE-2 and Senior scenarios

### 23. A CheckoutService has 14 dependencies and 900 lines. How would you investigate and refactor it without changing behavior?
First map use cases, side effects, invariants, and tests; do not split by line count alone. Group responsibilities such as pricing, inventory reservation, payment orchestration, and notification. Characterize current behavior with unit and integration tests, then extract cohesive collaborators behind explicit contracts in small steps. Preserve transaction and exception semantics, compare outputs, and deploy incrementally. The trade-off is temporary indirection and migration effort in exchange for isolated responsibilities.

### 24. A base class has 12 subclasses, and each overrides several methods. What signs suggest the hierarchy is unstable?
Warning signs include subclasses disabling inherited behavior, throwing UnsupportedOperationException, overriding template steps with incompatible assumptions, and frequent base-class changes breaking many subclasses. Check whether the Liskov Substitution Principle holds: every subtype must be usable where the base contract is expected. Consider composition, strategies, or smaller capability interfaces. Do not replace inheritance merely because the hierarchy is large; inspect contract violations first.

### 25. A method accepts a string status and has a large switch statement. Would you use an enum, State pattern, Strategy, or polymorphism?
Use an enum when the set of states is small and behavior remains simple. Use State when transitions and allowed operations vary by lifecycle state. Use Strategy when selecting an interchangeable algorithm, such as pricing or routing, rather than representing lifecycle. Polymorphism can remove conditional branching, but may be excessive for stable, trivial rules. Decide from change frequency, transition complexity, and the need to enforce legal transitions.

### 26. A method returns a mutable list held internally. Compare defensive copy, unmodifiable view, and exposing query methods.
A defensive copy returns a snapshot that callers may mutate without affecting the owner, but costs allocation. An unmodifiable view blocks mutation through that reference but may reflect later internal changes and does not protect against other aliases. Query methods expose only required information and provide the strongest encapsulation, but can lead to many methods. For domain aggregates, prefer intent-specific operations and immutable snapshots when collection inspection is required.

### 27. A domain object is shared across request threads. Which properties make it safe or unsafe?
Immutable state after safe publication is the simplest thread-safe design. Mutable shared fields need synchronization, locks, atomics, or confinement; compound invariants must be protected as one operation. A thread-safe collection does not automatically make a multi-step business operation atomic. Prefer request-scoped or immutable domain objects unless sharing is required, and document ownership and synchronization rules.

### 28. A service performs business calculations by reading fields from five domain objects. How would you identify feature envy and redistribute responsibilities?
Look for repeated access to another object's data followed by decisions that belong to that object's concept. Move a calculation to the object that owns the relevant invariant when it naturally belongs there, or create a domain service when several concepts genuinely participate. Avoid moving behavior merely to reduce getter calls. Validate the new ownership against cohesion, coupling, and the domain language.

### 29. A class has one public method and many private helpers. Is it necessarily violating SRP?
No. SRP concerns one reason to change, not method count or public API size. Private helpers may decompose one cohesive responsibility. A class violates SRP when it combines independently changing responsibilities, such as calculating tax and sending email. Evaluate change drivers and ownership rather than counting methods.

### 30. You need to add a new payment provider. Which existing types should change, and how can the design limit change impact?
Define a provider-neutral PaymentGateway contract and add an adapter for the new provider. Register/configure the adapter through dependency injection or a resolver; keep provider-specific request formats, credentials, and error mapping inside the adapter. Business policy should not branch on provider-specific classes. Tests should verify contract behavior and adapter mapping. Avoid a universal abstraction that cannot express provider-specific capabilities safely.

### 31. Two objects are equal before persistence but receive different generated IDs after saving. How should equality behave across the lifecycle?
This is a modeling decision that must be explicit. For entities, equality based on a generated ID is tricky before persistence because the ID is absent and later changes can break hash collections. Options include immutable application-assigned identity, reference identity until persistence with carefully defined post-persistence equality, or avoiding entities as hash keys. Do not use all mutable fields as a fallback without analyzing transitivity and lifecycle consistency.

### 32. A developer introduces an interface for every class to improve testability. What problems can this create?
It creates redundant types, navigation overhead, and abstractions without meaningful variation. Mocking every collaborator can also couple tests to implementation details and produce brittle interaction tests. Test through public behavior and use interfaces at genuine boundaries such as external systems, clocks, or replaceable policies. Concrete classes are often easy to test without an interface.

## Level 4 — Expert / Staff-level discussion

### 33. Describe how you would identify domain boundaries in a legacy service with duplicated business rules.
Trace business workflows, data ownership, change history, and the meaning of shared terms. Compare duplicated rules to find whether they are truly identical or merely share names while differing by context. Interview domain experts and inspect production decisions and exception paths. Establish a canonical owner for each rule, introduce characterization tests, and migrate call sites gradually. Avoid centralizing rules that belong to distinct bounded contexts.

### 34. How do you balance rich domain modeling against a simple transactional CRUD service?
Model complexity where business invariants, lifecycle transitions, and policy variation justify it. For simple create/read/update flows, DTOs and straightforward services may be clearer. Use a domain model when scattered procedural checks create correctness risks. Reassess as requirements evolve; architecture should reflect actual complexity, not ideology.

### 35. Explain how you would evolve a public object model without breaking existing consumers.
Treat public constructors, methods, serialization shape, and behavioral guarantees as contracts. Add compatible methods or fields with safe defaults, deprecate old APIs, and provide migration guidance. For serialized contracts, consider versioning and unknown-field behavior. Run compatibility tests against representative consumers and remove old behavior only through a communicated breaking release.

### 36. When can inheritance be appropriate in a framework or library API, and what compatibility obligations does it create?
Inheritance is useful when a framework intentionally offers a stable extension point, such as a template method with documented hooks. The base class must specify which methods may be overridden and what invariants subclasses must preserve. Changing protected methods, call order, or constructor behavior can break subclasses even if public signatures remain unchanged. Prefer composition or callbacks when extension contracts would otherwise be fragile.

### 37. How do you design object ownership and mutability in a high-throughput concurrent component?
Define ownership first: thread-confined, immutable shared, or synchronized shared. Keep mutable state narrowly scoped and minimize lock duration; use immutable snapshots or copy-on-write when reads dominate and updates are relatively rare. For compound invariants, protect the whole transition rather than individual fields. Benchmark contention and allocation before choosing a strategy.

### 38. How would you review a proposed abstraction that has one implementation today but several expected variants?
Ask whether the variants are concrete, independently meaningful, and likely to require different behavior. Identify the stable contract and variation points; avoid speculative methods for hypothetical futures. A small interface at a real boundary can be justified by a known roadmap or external dependency. Record the cost of indirection and a trigger for revisiting the design.

### 39. Explain a refactoring where reducing coupling increased indirection. How would you decide whether the trade-off was worthwhile?
Extracting a PaymentGateway interface and provider adapters reduces business logic's dependency on vendor SDKs but adds interfaces, mapping, and wiring. It is worthwhile when provider changes, testing, or isolation are meaningful and the boundary remains stable. Measure change impact, test complexity, and operational clarity. If the abstraction merely forwards every method and never isolates change, remove it.

### 40. How do you keep domain logic independent of Spring while still using dependency injection and transactions?
Keep domain classes as plain Java objects without Spring annotations or repository dependencies. Put use-case orchestration in application services; Spring can construct these services and apply transaction boundaries using annotations or explicit transaction configuration. Inject ports/interfaces into application services and implement adapters with Spring Data or external clients. This preserves testability and lets the domain model run without a Spring container.

## Level 5 — Machine-coding / design exercises

### 41. Design a thread-safe in-memory inventory reservation component. State invariants, API, object responsibilities, and tests.
Define invariants: available quantity never becomes negative; reserved quantity cannot exceed stock; a reservation can be confirmed or released only once; repeated commands are idempotent where required. API may include addStock, reserve(sku, quantity, requestId), confirm(reservationId), and release(reservationId). InventoryItem owns stock counters and atomic reservation decisions; Reservation owns its lifecycle; an application service coordinates lookup and persistence. Use a lock per SKU or an atomic/transactional storage mechanism, not a single global lock without measurement. Test oversell races, duplicate requests, invalid quantities, expiry, confirm-release races, and conservation of stock.

### 42. Design a configurable pricing engine supporting fixed, percentage, and member-specific discounts.
Represent monetary values with a Money value object and policies with a DiscountPolicy contract. Implement FixedDiscount, PercentageDiscount, and MemberDiscount; define deterministic ordering, eligibility, caps, rounding, currency, and stacking rules. A PricingEngine applies policies to an immutable pricing context and returns a breakdown rather than mutating the cart. Test boundary values, rounding, invalid currency, policy precedence, and combinations. Avoid using floating-point double for money.

### 43. Refactor a monolithic notification service supporting email, SMS, and push into cohesive components.
Separate notification intent/template rendering, channel selection, and channel delivery. Define a NotificationChannel contract and adapters for email, SMS, and push; isolate provider SDKs in adapters. Keep application orchestration responsible for selecting channels and recording outcomes, while domain policies decide preferences and eligibility. Include retry classification and idempotency at the appropriate boundary. Test routing, rendering, provider failures, and unsupported channels.

### 44. Design a reservation lifecycle with expiry, cancellation, confirmation, and audit history.
Model explicit states such as HELD, CONFIRMED, CANCELLED, and EXPIRED, with legal transitions and guards. Store expiry time and enforce expiration during commands; a background expiry process may accelerate cleanup but must not be the only correctness mechanism. Keep an append-only audit record of actor, time, transition, and reason. Test boundary timing, duplicate commands, concurrent confirm/cancel, and illegal transitions.

### 45. Implement a Money value object with currency-safe arithmetic, equality, comparison, and tests.
Use immutable fields: amount represented by BigDecimal and a currency code or Currency. Validate scale/rounding according to currency policy. add, subtract, and compareTo must reject mismatched currencies; equals/hashCode should include normalized amount and currency. Avoid silently rounding during arbitrary arithmetic; make rounding policy explicit at business boundaries. Test equality, scale normalization, overflow/precision expectations, negative values where permitted, and currency mismatch.

## Review checklist
- Does the answer identify the invariant or contract?
- Does it give a concrete backend example?
- Does it explain why one design is preferred and when it is not?
- Does it cover failure, lifecycle, concurrency, and test implications where relevant?
