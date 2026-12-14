# Chapter 17 — Answers and Explanations

## Beginner

### 1. Transaction Script
A procedural organization where each use case has a script that coordinates validation, calculations, and persistence. It is straightforward for simple domains but can duplicate rules across scripts as complexity grows.

### 2. Transaction Script versus Domain Model
Transaction Script organizes behavior around operations; Domain Model organizes behavior and invariants around business concepts. Neither is universally superior. Choose based on complexity, rule reuse, and lifecycle behavior.

### 3. Service Layer
It defines application operations and coordinates domain objects, repositories, gateways, authorization, and transaction boundaries. It should orchestrate rather than become the sole home for all business rules.

### 4. DTO
A DTO carries data across a boundary, such as HTTP or process communication. It should be shaped for that contract and not expose persistence lifecycle or internal domain state by accident.

### 5. Gateway
A gateway encapsulates interaction with an external system or resource, translating protocol details and errors into a local interface. It keeps provider details out of business logic.

## Intermediate

### 6. Active Record versus Data Mapper
Active Record combines data and persistence operations on the object. Data Mapper keeps domain objects persistence-agnostic and maps them separately. Active Record is simpler for straightforward CRUD; Data Mapper better isolates rich domain behavior.

### 7. Unit of Work
It tracks changes made during a business transaction and coordinates inserts, updates, and deletes at commit. Many ORMs implement this pattern. It is not itself identical to the database transaction.

### 8. Identity Map
It maintains one in-memory instance for a given persistent identity within a unit of work. This avoids duplicate objects representing the same row and helps maintain consistent changes within that scope.

### 9. Repository versus DAO
DAO typically abstracts low-level persistence operations and may be table/query-oriented. Repository presents a domain-oriented collection abstraction for aggregate roots. The terms overlap in practice; the contract's purpose matters more than the label.

### 10. Table Module
It groups behavior for a table or record set, often useful in data-centric applications with limited object identity/lifecycle. It is less suitable when rich aggregate invariants span multiple related objects.

## Advanced

### 11. Service Layer and Domain Model
The service layer expresses use cases and coordinates; domain objects enforce invariants and perform domain calculations. If service methods contain every conditional and setter, the model may be anemic. If entities call infrastructure, boundaries are leaking.

### 12. Multiple abstractions
Stacking DAO, repository, generic CRUD service, mapper, and ORM repository can add pass-through code with no distinct policy. Keep each layer only when it isolates a real concern or provides a meaningful contract.

### 13. Domain-to-relational mapping
Map aggregate identity, value objects, collections, and ownership explicitly. Choose normalized tables or value columns based on query and consistency needs. Keep ORM mapping details in infrastructure and test constraints/migrations against the real database.

### 14. Unknown gateway outcome
Represent timeout/connection loss after request submission as an unknown result, not definite failure. Return operation identity and support status lookup/reconciliation. The application layer decides whether to wait, retry idempotently, or compensate.

### 15. Rich model versus scripts
Use scripts for simple workflows with few shared rules. Use a rich model when entities have lifecycle, invariants, and behavior reused across use cases. Start simple and refactor when duplication or invalid states become recurring problems.

## Expert / Staff

### 16. Invoice application
Invoice aggregate owns line items, totals, currency, and lifecycle invariants. Application service coordinates create/issue/pay use cases and transaction. Repository persists aggregate; mapper handles relational shape; tax gateway translates external tax service. DTOs serve API boundaries. Outbox handles invoice-issued integration event.

### 17. Incremental Active Record migration
Identify one rule duplicated across controllers/job, extract a domain policy or behavior while preserving existing persistence. Introduce a service/use-case boundary, map only the selected workflow to domain objects, and add characterization tests. Avoid a full rewrite.

### 18. Unit of Work versus transaction
Unit of Work tracks in-memory changes and coordinates persistence statements. Database transaction provides atomicity/isolation/durability. The Unit of Work typically flushes changes within a DB transaction; commit is still controlled by the transaction manager.

### 19. Avoid anemic model
Move invariant-preserving operations into domain objects, make setters private/package-scoped, and expose meaningful methods. Keep orchestration in services. Review whether each rule has one authoritative owner.

### 20. Pattern value
Measure reduced duplication, clearer ownership, fewer invalid states, simpler tests, and safer change. A pattern that adds indirection without improving these outcomes is not a win.

## Scenario answers

### 21. Duplicated rules
Add characterization tests for existing behavior, extract the shared domain policy, route controllers and job through one application use case, then remove duplicate logic. Preserve transaction semantics and rollout incrementally.

### 22. ORM leakage
Return domain objects or explicit read DTOs from repository/application boundaries. Map ORM entities inside persistence adapter. Controller serializes response DTO, not lazy ORM graph. Add tests that serialization does not trigger database access.

### 23. Two gateways plus DB update
Application service orchestrates. Keep DB transaction short and do not hold it across network calls. Persist workflow intent, call gateways with idempotency, record outcomes, and use outbox/saga where steps cannot be atomic. Domain model owns state-transition invariants.
