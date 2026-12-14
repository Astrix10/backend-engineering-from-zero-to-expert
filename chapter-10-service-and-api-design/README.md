# Chapter 10 — Service and API Design

## Outcomes
Design application services and public interfaces that express use cases, validate inputs, preserve domain boundaries, and remain evolvable. This chapter focuses on component-level API contracts, not distributed deployment topology.

## Design principles
- Model APIs around use cases and resources, not database tables.
- Separate transport DTOs, application commands/results, and domain objects.
- Keep controllers/adapters thin; put orchestration in application services and business invariants in the domain.
- Make validation layered: syntax at the boundary, business invariants in the domain.
- Define error semantics, pagination, filtering, idempotency, and versioning deliberately.
- Avoid leaking ORM entities, vendor SDK types, or internal exceptions.

## HTTP contract checklist
- Correct method and resource semantics; safe/idempotent behavior documented.
- Explicit request/response schemas and field constraints.
- Stable error envelope with machine-readable code, human-readable message, and correlation identifier.
- Consistent status codes; distinguish validation, authorization, conflict, not-found, and transient failures.
- Pagination contract with deterministic ordering and cursor semantics where needed.
- Compatibility rules for additive and breaking changes.
- Authentication and authorization are separate checks.

## Layering example
HTTP Controller → Application Service → Domain Model → Repository Port; outbound payment/email clients are adapters behind interfaces. Controller maps HTTP to command and result to response. Application service manages transaction and orchestration. Domain model enforces invariants.

## Idempotency
For operations that may be retried, scope an idempotency key to caller/operation, store request fingerprint and outcome, reject key reuse with a different payload, and define retention. The key record and business effect must be coordinated transactionally. Idempotency is not merely a cache lookup.

## Lab
Design an API for creating and cancelling a reservation. Include OpenAPI-style request/response examples, validation, error mapping, idempotency, pagination for search, authorization rules, and compatibility notes.

## Acceptance criteria
- No persistence entity is serialized directly.
- Error contract is stable and actionable.
- Retry semantics are explicit for mutations.
- Application orchestration and domain invariants are separated.
- API changes have compatibility and deprecation plans.


## Practical expansion
- [Practical implementation lab](labs/practical-implementation/README.md)
- [Practical design models](diagrams/practical-models.md)


## Runnable Java implementation
- [customer-order-api-contract Maven project](labs/customer-order-api-contract/README.md) — Java 21+ source and JUnit 5 tests.
