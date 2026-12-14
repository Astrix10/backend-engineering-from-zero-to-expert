# Chapter 09 — Domain Modeling and DDD Building Blocks

## Outcomes
Model a business domain without turning the codebase into an anemic collection of CRUD records. Identify entities, value objects, aggregates, repositories, domain services, domain events, bounded contexts, and invariants.

## Core concepts
- **Ubiquitous language:** use business vocabulary consistently in requirements, code, tests, and conversations.
- **Entity:** identity persists while attributes change; equality is identity-based within its domain semantics.
- **Value object:** immutable concept defined by its values (Money, EmailAddress, DateRange); validate at construction.
- **Aggregate:** consistency boundary with one root controlling access to internal objects.
- **Repository:** collection-like abstraction for loading and saving aggregate roots, not a generic DAO for every table.
- **Domain service:** stateless domain operation that does not naturally belong to one entity/value object.
- **Domain event:** immutable fact that something meaningful happened; name in past tense.
- **Bounded context:** boundary within which a model and its language have a precise meaning.

## Modeling workflow
1. Discover actors, commands, queries, policies, business rules, and lifecycle states.
2. Extract nouns, then challenge whether each is an entity, value object, role, or external concept.
3. State invariants in plain language before designing classes.
4. Choose aggregate boundaries around invariants and transactional consistency—not table relationships.
5. Make state changes through behavior on the aggregate root.
6. Persist roots through repositories; publish domain events after successful state transitions.
7. Test invariants independently of infrastructure.

## Example: order placement
An Order aggregate owns OrderLines and enforces: an order cannot be submitted when empty; quantities are positive; a submitted order cannot be edited. Money is a value object with currency-aware arithmetic. Inventory is a separate aggregate; do not create a giant Order aggregate that locks inventory, customer, catalogue, and payment together.

## Common failure modes
- One aggregate per database table.
- Public setters that allow invariant bypass.
- Treating every noun as an entity.
- Cross-aggregate object graphs and synchronous mutation of unrelated roots.
- Publishing events before transaction commit.
- Calling a repository from inside an entity.
- Using DDD terminology without meaningful domain complexity.

## Practical lab
Model a subscription domain. Define Subscription, Plan, Money, BillingPeriod, and SubscriptionId. Write at least five invariants, decide aggregate boundaries, define repository contracts, and model SubscriptionActivated and SubscriptionCancelled events. Explain which rules belong in the aggregate and which require a domain service.

## Acceptance criteria
- Value objects are immutable and validate themselves.
- Aggregate roots protect all invariants.
- Repository interfaces operate on aggregate roots.
- Domain events represent facts, not commands.
- Cross-aggregate consistency and eventual consistency assumptions are explicit.

## Interview focus
Be ready to justify aggregate boundaries, entity/value-object equality, domain-event timing, and when DDD is unnecessary.


## Practical expansion
- [Practical implementation lab](labs/practical-implementation/README.md)
- [Practical design models](diagrams/practical-models.md)


## Runnable Java implementation
- [subscription-aggregate Maven project](labs/subscription-aggregate/README.md) — Java 21+ source and JUnit 5 tests.
