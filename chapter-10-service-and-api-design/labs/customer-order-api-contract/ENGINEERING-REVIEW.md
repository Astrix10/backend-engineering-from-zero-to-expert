# Engineering Review — Customer Order API Contract

## API contract concerns
Pagination must be bounded; offset calculation must avoid integer overflow. Define validation errors, stable sorting, authorization scope, idempotency semantics, and optimistic concurrency behavior in the contract rather than leaving them to framework defaults.

## Request flow
```mermaid
sequenceDiagram
    participant Client
    participant API as Controller
    participant App as Application service
    participant Repo as Repository
    Client->>API: GET /orders?page&size&sort
    API->>API: validate and authenticate
    API->>App: listOrders(criteria, scope)
    App->>Repo: query bounded page
    Repo-->>App: records + page metadata
    App-->>API: response DTO
    API-->>Client: 200 + pagination metadata
```

## Test matrix
Negative page, zero/oversized size, offset overflow, unsupported sort field, empty result, authorization boundaries, duplicate idempotency key, stale version/ETag, and stable ordering under equal sort values.

## Senior-level review
Offset pagination degrades for deep pages and can drift under concurrent inserts. Use keyset pagination for large datasets, a deterministic tie-breaker, query allowlists, and indexes matching filter/sort patterns. Never expose persistence entities directly as API DTOs.

## Interview extensions
Design cursor pagination; explain ETag/If-Match; distinguish 400, 401, 403, 404, 409, and 422; design idempotent POST semantics.
