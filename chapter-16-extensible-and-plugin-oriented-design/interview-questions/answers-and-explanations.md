# Chapter 16 — Answers and Explanations

## Beginner

### 1. Extension point
A defined boundary where behavior can be supplied or varied without changing the stable core. It should correspond to a real axis of change and have an explicit contract.

### 2. Strategy
Strategy encapsulates interchangeable algorithms behind a common interface. The caller selects or receives a strategy and delegates behavior. It is useful for pricing, routing, tax, or retry policy variants.

### 3. Core-owned interface
The core should define the capability it requires, preventing external provider models from dictating domain design. Adapters translate provider semantics into the core contract. This is dependency inversion and an anti-corruption boundary.

### 4. Adapter
An adapter converts one interface/model into another. It maps request/response formats, errors, units, and capabilities so the core does not depend on vendor-specific details.

### 5. Abstraction harm
Every abstraction adds indirection, concepts, and maintenance cost. Speculative interfaces can freeze the wrong contract. Introduce extension points when variation is real and likely to recur.

## Intermediate

### 6. Provider registry
Define NotificationProvider with id, supported channels, and send operation. Register implementations by unique id, validate duplicates at startup, and resolve through an explicit routing policy. Keep provider construction in DI configuration, not business logic.

### 7. Compile-time versus runtime
Compile-time wiring is simpler, type-safe, and easier to debug. Runtime discovery supports independently packaged extensions but adds classloading, compatibility, security, and lifecycle complexity. Choose based on actual deployment needs.

### 8. Configuration validation
Use typed configuration objects, schema validation, required secret checks, and provider-specific validation at startup. Report the exact provider/property without exposing secret values. Do not wait until the first customer request to discover invalid configuration.

### 9. Exception isolation
Translate provider errors into a small domain/application taxonomy: transient, rejected, invalid request, unknown outcome, and permanent configuration. Preserve provider diagnostics in protected logs while exposing safe codes to callers.

### 10. Metrics decorator
Wrap the provider interface and record duration, result category, and attempt count before delegating. Ensure labels are bounded (provider/channel, not user ID) to avoid cardinality explosions. Decorator ordering should be explicit.

## Advanced

### 11. Contract versioning
Prefer additive compatible changes, capability negotiation, and explicit semantic versioning. Define deprecation windows and compatibility tests. If semantics change incompatibly, create a new interface/version and adapt old providers during migration.

### 12. Different capabilities
Expose capability metadata or focused interfaces rather than one giant interface with many unsupported methods. Routing should verify capability before selection. Model unsupported capability as explicit result/configuration failure, not runtime surprise.

### 13. Lifecycle/thread safety
Specify initialization, readiness, start/stop, concurrent invocation, resource ownership, timeout behavior, and whether callbacks may block. Host should control lifecycle and avoid invoking arbitrary plugin code while holding core locks.

### 14. Containment
Use bounded executors, timeouts, circuit breakers, resource quotas, and process isolation for untrusted or failure-prone plugins. In-process plugins share memory and can crash the host; stronger isolation requires separate process/container boundaries.

### 15. Adapter tests
Create provider contract tests for mapping, error classification, idempotency, timeout, and capability behavior. Run them against fakes and provider sandbox where available. Contract suite should be reusable across implementations.

## Expert / Staff

### 16. Multi-tenant payment framework
Define a domain-owned PaymentGateway port with authorization/capture/refund/query and idempotency semantics. Provider adapters map provider APIs. A routing policy selects by tenant, currency, region, capability, and health, with explicit fallback rules. Persist provider and operation identifiers for reconciliation. Secrets are tenant-scoped and never passed through domain objects.

### 17. Provider rollout
Register provider but keep routing disabled by default. Use deterministic configuration/feature flags, canary tenant cohorts, health and outcome metrics, and explicit rollback. Persist provider choice per payment attempt so retries do not unexpectedly switch providers.

### 18. Secrets and untrusted extensions
Use a secret manager and least-privilege scoped credentials; never expose secrets in plugin metadata/logs. Treat third-party code as untrusted: process isolation, signed artifacts, allowlists, resource limits, and audit. In-process plugin APIs are not a security sandbox.

### 19. Modular monolith
Prefer it when teams deploy together, extension authorship is internal, and runtime isolation is unnecessary. Modules with explicit ports often provide enough extensibility without dynamic loading and distributed operational cost.

### 20. Retiring contract
Stop new implementations, inventory usage, publish deprecation and replacement, provide adapters/migration tests, observe adoption, then remove after agreed window. Do not remove based only on repository search if runtime-loaded plugins exist.

## Scenario answers

### 21. Tax provider fields
Keep core TaxCalculationRequest focused on domain concepts. Add an optional typed context or capability-specific extension payload only if semantics are understood; otherwise introduce a provider-specific adapter configuration that maps core facts into provider fields. Avoid arbitrary Map<String,Object> as the permanent domain contract.

### 22. Duplicate resolution
Fail startup on ambiguous duplicate identity unless priority is explicitly part of the contract. Define stable tie-breakers and log the selected implementation. Silent classpath-order selection is not deterministic enough.

### 23. Shutdown hang
Give plugins a bounded stop deadline, interrupt/cancel owned tasks, close resources, and record shutdown failures. Do not wait indefinitely. For untrusted plugins, process isolation allows the host to terminate the process after grace period.
