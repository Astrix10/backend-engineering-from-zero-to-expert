# Chapter 09 — Answers and Explanations

## Beginner

### 1. What problem does DDD solve?
DDD helps teams build software whose model reflects complex business rules. It creates a shared language between domain experts and engineers and provides modeling tools for separating concepts and protecting invariants. It is not a framework or a requirement for every CRUD application.

### 2. Entity versus value object
An entity is distinguished by identity across time: the same Order remains the same order when its status changes. A value object is defined by its values: two Money values with equal amount and currency can be interchangeable. Prefer immutable value objects and explicit identity for entities.

### 3. Ubiquitous language
It is the precise vocabulary used by domain experts and developers within a bounded context. Record definitions and examples, use the terms in class names, API contracts, tests, and discussions, and challenge ambiguous words. The language is contextual; “Account” may mean different things in billing and identity.

### 4. Aggregate root
The root is the only externally accessible entry point for changing an aggregate. It validates operations and protects invariants across its internal entities and value objects. Callers should request behavior, not mutate internal collections.

### 5. Repository responsibility
A repository loads and saves aggregate roots while hiding persistence mechanics. It should not become a generic query builder or expose ORM internals to the domain. Complex read projections may use dedicated query services.

## Intermediate

### 6. Identifying aggregate boundaries
Start from invariants and consistency requirements. Ask which facts must change atomically and which object can enforce them without loading a huge graph. Keep aggregates small; coordinate separate roots through application services, domain events, or explicit workflows.

### 7. Why protect aggregate internals?
Direct mutation bypasses validation, lifecycle rules, and concurrency checks. Expose intention-revealing methods such as addLine or submit, and return immutable views rather than mutable collections.

### 8. Domain service versus application service
A domain service contains a domain operation that does not naturally belong to one entity or value object and should remain independent of infrastructure. An application service orchestrates a use case: authorization, loading aggregates, invoking domain behavior, saving, and coordinating external ports. It should not duplicate domain rules.

### 9. Domain event versus command
A command requests that something happen and may be rejected; a domain event records that something happened. Commands are usually imperative (SubmitOrder); events are past-tense facts (OrderSubmitted). Events should be immutable and carry enough identity/version information for consumers.

### 10. Generic repository risks
A generic repository often exposes operations that do not make sense for every aggregate, leaks persistence semantics, and encourages table-centric design. Prefer intention-revealing contracts such as OrderRepository.findOpenByCustomer and save(Order).

## Advanced

### 11. Operation spanning aggregates
Do not automatically merge aggregates. Use an application service to coordinate them, define the consistency guarantee, and use a saga/process manager or compensating action when the workflow spans transactions. If a rule truly requires atomic consistency, reconsider whether the boundary is wrong—but do not expand it reflexively.

### 12. Behavioral value objects
A value object should own behavior intrinsic to its concept: Money.add validates currency compatibility; DateRange.overlaps expresses interval semantics. Avoid wrappers that merely rename primitives without validation or domain meaning.

### 13. Optimistic concurrency
Persist an aggregate version. An update succeeds only if the stored version matches the version originally read; otherwise return a conflict and let the application retry or surface a concurrency error. This prevents lost updates without holding long-lived locks.

### 14. Bounded contexts
A bounded context limits where a model's terms and rules are valid. Separate contexts can use distinct models and translate through explicit contracts or an anti-corruption layer, avoiding one universal model overloaded with incompatible meanings.

### 15. Oversized aggregate risks
Large aggregates increase lock contention, load cost, accidental coupling, and deployment coordination. They make unrelated changes conflict. Split around independent invariants and coordinate workflows explicitly.

## Expert / Staff

### 16. Order, inventory, payment, shipment boundaries
A reasonable starting point is Order (commercial intent and lines), Inventory (stock reservation), Payment (authorization/capture/refund lifecycle), and Shipment (fulfilment and tracking). Order placement coordinates them. Define reservation expiry, payment authorization failure, partial fulfilment, and compensation explicitly. Exact boundaries depend on business invariants and ownership.

### 17. Regional meaning changes
Keep a stable shared concept only where semantics genuinely match. Use context-specific models for regional tax, invoicing, or regulatory rules, and translate through explicit adapters. Version policies and make jurisdiction explicit rather than scattering country conditionals across a universal entity.

### 18. Multiple write channels
All write paths must invoke the same domain behavior or a shared application command boundary. Avoid direct SQL updates that bypass invariants. Message consumers need idempotency and version checks; batch jobs should use the same validated commands or carefully designed bulk domain operations.

### 19. Outbox and domain events
A domain event is a business fact; the outbox is a reliable persistence mechanism for publishing integration messages. Save aggregate state and an outbox record in one database transaction, then relay the record asynchronously. This avoids the dual-write gap between database commit and broker publish. Consumers still need idempotency.

### 20. When not to use tactical DDD
Avoid heavy aggregates and domain layers for simple CRUD, reporting, or low-rule internal tools. Use the smallest model that keeps change safe. DDD has a learning and maintenance cost and should be proportional to domain complexity.

## Scenario answers

### 21. Multi-seller cart
Model the buyer's cart as a shopping experience, then split confirmed commercial orders by seller if seller policies and fulfilment are independent. Each seller order owns its lines and cancellation policy. Inventory reservation, payment allocation, and shipment are separate capabilities or contexts. Clarify whether checkout is all-or-nothing or permits partial success; that decision changes the workflow and compensation design.

### 22. Subscription renewal
Subscription owns lifecycle and entitlement intent; Payment owns payment attempts and outcomes; Entitlement may be its own context if access has independent rules. Renewal is a workflow with states such as due, payment-pending, active, past-due, and cancelled. Use a stable renewal idempotency key, persist attempts, and emit events only after durable state changes. Define grace periods and duplicate/late callback behavior.

### 23. CRUD-heavy codebase
Map business capabilities and change hotspots, interview domain experts, and identify rules currently hidden in controllers, SQL, and jobs. Pilot one complex workflow. Introduce DDD only where it improves invariant protection, language, or change isolation; do not rename every table into an aggregate.
