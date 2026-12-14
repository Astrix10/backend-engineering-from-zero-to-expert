# Chapter 17 — Enterprise Design Patterns

## Outcomes
Recognize and apply enterprise patterns for transaction scripts, domain models, data mapping, gateways, unit of work, identity maps, service layers, and integration boundaries—while understanding when a simpler design is better.

## Pattern catalogue
- **Transaction Script:** organize business logic as procedures per use case; effective for simple workflows, but can duplicate rules as complexity grows.
- **Domain Model:** represent business behavior and invariants in domain objects.
- **Table Module:** one object handles domain logic for a database table; useful in data-centric systems, but can become table-bound.
- **Service Layer:** defines application operations and coordinates transactions.
- **Data Mapper:** separates domain objects from persistence representation.
- **Repository:** collection-like aggregate persistence boundary.
- **Unit of Work:** tracks changes and coordinates persistence in a transaction.
- **Identity Map:** ensures one in-memory object instance per database identity within a unit of work.
- **Gateway:** encapsulates access to an external system.
- **Data Transfer Object:** carries data across process/layer boundaries.

## Choosing patterns
Select based on domain complexity, persistence model, transaction needs, and team familiarity. Patterns are vocabulary for trade-offs, not mandatory layers. Avoid combining Active Record, Data Mapper, Repository, and generic DAO indiscriminately.

## Lab
Refactor a procedural invoice workflow into a service layer plus domain model. Add a repository port, persistence mapper, and gateway for tax calculation. Compare complexity and testability before/after.

## Acceptance criteria
- Each pattern has a clear responsibility.
- Domain logic does not leak into persistence or transport adapters.
- Transaction coordination has one clear owner.
- No duplicate abstraction over the same responsibility.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [unit-of-work Maven project](labs/unit-of-work/README.md) — Java 21+ source and JUnit 5 tests.
