# Engineering Review — Subscription Aggregate

## Aggregate invariants
A subscription owns its lifecycle and guards legal activation/cancellation. Identify which facts must be consistent within one transaction (status, plan, billing period) and which belong to other aggregates (invoice, payment, customer profile).

## Interaction
```mermaid
sequenceDiagram
    participant App as Application service
    participant Repo as SubscriptionRepository
    participant Agg as Subscription
    App->>Repo: load(subscriptionId)
    Repo-->>App: aggregate
    App->>Agg: activate(at)
    Agg->>Agg: validate lifecycle invariant
    Agg-->>App: domain event
    App->>Repo: save(aggregate, expectedVersion)
    App-->>App: publish via outbox after commit
```

## Test matrix
Valid and invalid transitions, repeated activation, cancellation before activation, plan changes, temporal boundaries, and optimistic concurrency conflicts.

## Senior-level review
Keep aggregate boundaries small; do not load an entire customer graph to change subscription status. Enforce invariants inside the aggregate and version writes in persistence. Events should carry stable identifiers and schema versions. Avoid calling payment gateways inside aggregate methods.

## Interview extensions
Choose aggregate roots; model renewal and grace periods; handle concurrent cancel/renew; explain eventual consistency and domain events vs integration events.
