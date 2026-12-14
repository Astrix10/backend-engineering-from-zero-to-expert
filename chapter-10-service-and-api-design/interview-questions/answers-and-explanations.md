# Chapter 10 — Answers and Explanations

## Beginner

### 1. Controller versus application service
The controller handles transport concerns: parse request, authenticate/authorize at the boundary, map DTOs, call a use case, and map the result. The application service orchestrates the use case, transaction, repositories, and external ports. Domain objects enforce business invariants. A controller should not contain workflow rules.

### 2. DTOs versus persistence entities
DTOs are external contracts; persistence entities reflect storage mapping. Coupling them lets schema changes leak into APIs, exposes lazy-loading and sensitive fields, and creates mass-assignment risks. Map explicitly between request, command, domain, and response models.

### 3. Safe and idempotent
A safe method is intended not to change server state (GET, HEAD). An idempotent method has the same intended effect when repeated (PUT, DELETE); POST is not inherently idempotent. A request can be operationally idempotent through an idempotency-key contract.

### 4. Status codes
400: malformed or invalid request syntax; 401: authentication is missing/invalid; 403: authenticated but not permitted; 404: resource absent or intentionally concealed; 409: state conflict; 422: syntactically valid content that fails semantic validation where the API adopts that convention. Consistency matters more than dogma.

### 5. Stable contract
Documented semantics, predictable schemas, stable error codes, compatibility rules, deterministic pagination, and explicit retry behavior. Clients should not depend on undocumented implementation details.

## Intermediate

### 6. Reservation creation
Use POST /reservations with an Idempotency-Key header. Validate the payload and caller permissions, compute a canonical request fingerprint, then atomically claim a key scoped to caller and operation. On first use create reservation and persist outcome in the same transaction. Same key/same fingerprint returns original outcome; same key/different fingerprint returns conflict. Define in-progress behavior and expiry.

### 7. Cursor versus offset
Offset is simple and supports arbitrary page jumps but large offsets can be expensive and concurrent inserts cause shifting/duplicates. Cursor pagination uses a stable ordering tuple (for example createdAt plus id) and a continuation token; it scales better for feeds but does not naturally jump to page N. Cursor tokens should be opaque or signed and bind filters/order.

### 8. Validation layers
Boundary validation checks shape, required fields, format, size, and enum syntax. Application validation checks use-case permissions and orchestration preconditions. Domain validation protects invariants regardless of caller. Do not duplicate every rule in every layer; keep the authoritative rule close to the state it protects.

### 9. Partial validation errors
Return a stable list of field-level errors with field path, machine code, and safe message. Avoid returning stack traces or internal class names. Specify whether validation stops at first failure or aggregates independent failures.

### 10. Exception leakage
Translate internal exceptions into public error codes at the adapter boundary. Log detailed diagnostics with correlation ID and protected context; return only safe messages. Never expose SQL, credentials, stack traces, or provider payloads.

## Advanced

### 11. Versioning and deprecation
Prefer additive compatible changes, tolerant readers, and explicit deprecation windows. Use URI, header, or media-type versioning consistently if breaking versions are necessary. Publish sunset dates, migration guides, usage telemetry, and owner contacts. Keep old versions isolated enough to retire safely.

### 12. Concurrent idempotency
Enforce a unique constraint on the idempotency scope/key in durable storage. A transaction claims the key and records fingerprint plus outcome. Concurrent requests race on the unique key; the loser reads the winner's state and returns the stored outcome or a defined in-progress response. Cache-only locking is insufficient across process restarts.

### 13. Long-running operations
Return 202 Accepted with an operation resource or job identifier and a status URL. Model states, progress, terminal result, cancellation semantics, and expiry. Do not hold an HTTP request open indefinitely. Notify via webhook/events only as an additional delivery mechanism.

### 14. Resource versus action endpoints
Resource-oriented APIs use standard HTTP semantics and compose well. Action endpoints can clarify domain commands that do not map naturally to CRUD (approve, capture, cancel). Avoid RPC-style sprawl; choose names that express business intent and document state transitions.

### 15. Filtering and sorting
Expose a bounded allowlist of filter and sort fields, validate operators and values, cap page size, and ensure indexes support common patterns. Never accept raw SQL, property paths, or unrestricted query fragments from clients.

## Expert / Staff

### 16. Shared error model
Define a small platform contract: stable code, category, safe message, field errors, correlation ID, and retryability guidance. Provide libraries and conformance tests, but allow domain-specific codes. Measure error rates and review breaking changes centrally.

### 17. Payment timeout after commit
The client retries with the same idempotency key or queries the operation/payment resource. The server returns the stored result rather than charging again. Persist key, fingerprint, state, and final response with the payment operation. Provider idempotency keys should be mapped consistently and callbacks reconciled.

### 18. Scalar to object evolution
Add a new structured field while retaining the old scalar during a migration window. Dual-read/dual-write carefully, define precedence, instrument client usage, migrate clients, then deprecate and remove the scalar in a breaking version. Do not silently change the type in place.

### 19. Mass assignment
Bind requests to narrow command DTOs containing only writable fields. Explicitly authorize each state transition and field; never bind arbitrary JSON to domain or ORM entities. Ignore or reject unknown fields consistently and test privilege-sensitive fields.

### 20. API review
Review authentication, object-level authorization, input constraints, data minimization, error leakage, idempotency, concurrency, pagination, rate limits, observability, compatibility, and operational ownership. Ask how clients recover from timeout and partial failure.

## Scenario answers

### 21. Simultaneous duplicate creates
Use a durable unique key scoped by tenant/user and operation. A transaction claims the key, creates the reservation, and stores the outcome. The second request blocks or conflicts on the unique constraint, then reads and returns the original result. Define behavior for a request still processing and for a failed transaction.

### 22. Large search
Use allowlisted filters, indexed sort keys, a stable tie-breaker, bounded page size, and cursor pagination. Reject unsupported combinations and cap expensive ranges. Consider a read model if search semantics differ substantially from transactional storage.

### 23. Long-lived mobile clients
Use additive changes, capability detection, tolerant parsing, explicit API versions for unavoidable breaks, staged rollout, telemetry by client version, and published deprecation deadlines. Maintain contract tests for supported versions and avoid removing fields based only on low recent traffic.
