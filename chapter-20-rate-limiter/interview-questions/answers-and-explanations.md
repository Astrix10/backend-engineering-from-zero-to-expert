# Chapter 20 — Answers and Explanations: Rate Limiter

### 1. Purpose
Protect capacity, prevent abuse, enforce quotas, and provide fair access. It limits request rate, not necessarily simultaneous work.

### 2. Fixed window versus sliding log
Fixed window counts requests in discrete intervals and is cheap but permits boundary bursts. Sliding log stores timestamps and enforces an exact rolling window but costs O(n) memory per active key and cleanup work.

### 3. Token bucket
Tokens accumulate at a configured rate up to capacity. Each request consumes tokens; if enough exist it is allowed. Capacity defines burst size and refill rate defines sustained rate.

### 4. Rate versus concurrency
Rate limits arrivals per unit time. Concurrency limits in-flight operations. A service may need both: rate control protects quotas; concurrency control protects scarce resources and tail latency.

### 5. 429
HTTP 429 indicates the caller exceeded a rate limit. Include a stable error code and Retry-After when meaningful; do not reveal sensitive quota internals.

### 6. Refill
T' = min(C, T + max(0, now-lastRefill)*r). If T' covers request cost, subtract cost and allow; otherwise reject. Update lastRefill consistently. Use fractional tokens or fixed-point arithmetic to avoid systematic rounding loss.

### 7. Monotonic time
Wall clocks can jump due to NTP or manual changes. Monotonic time measures elapsed duration and is appropriate for local refill calculations. Persisted/distributed timestamps need a consistent strategy and bounded clock-skew assumptions.

### 8. Key selection
Choose the identity aligned with policy: authenticated user/API key for customer quotas, tenant for isolation, IP for unauthenticated abuse, route for endpoint-specific cost. Trust proxy headers only from known proxies and combine keys to prevent evasion.

### 9. Boundary burst
A caller can send the full quota just before a fixed window ends and another full quota immediately after it begins. Sliding windows or token buckets smooth this behavior.

### 10. Retry-After
For token bucket deficit d and refill rate r, approximate wait as d/r seconds, rounded up, provided refill is possible. For window counters, calculate time until reset. If global overload has no predictable recovery, avoid misleading precise retry times.

### 11. Redis token bucket
Store tokens and last-refill timestamp per key. Execute a single Lua script that reads, refills, checks cost, updates state, and sets expiry atomically. Return allowed/remaining/retry delay. Use bounded key format and monitor script latency.

### 12. Atomicity
Separate read and write allows concurrent requests to both observe the same token balance and both consume it. The entire state transition must be serialized atomically by script, transaction, or compare-and-set.

### 13. Fail-open/closed
Fail-open preserves availability but may permit abuse or overload. Fail-closed protects resources but can deny legitimate traffic during limiter outage. Choose per endpoint risk; login/payment mutation may differ from public low-cost reads. Consider local emergency limits as a degraded mode.

### 14. Key growth
Set TTL based on refill/window horizon, cap key cardinality, normalize identity, and clean expired state. Avoid arbitrary client-supplied keys and monitor memory. For high cardinality, use approximate aggregation or tiered controls.

### 15. Weighted costs
Assign a cost per operation and consume that many tokens. Keep costs bounded and version policy. Ensure token bucket capacity can admit the most expensive valid operation or define special handling.

### 16. Hierarchical limits
Evaluate several buckets: IP abuse, user quota, tenant quota, and global protection. Define evaluation order and atomicity expectations. If buckets are in one Redis script, update all consistently; otherwise partial consumption needs compensation or accepted semantics.

### 17. Tenant fairness
Use per-tenant quotas, concurrency bulkheads, weighted fair queues, and reserved capacity for critical tenants. A global limit alone allows noisy-neighbor behavior.

### 18. Multi-region
Options include per-region quotas with allocated shares, centralized global coordination, or eventually consistent token leasing. Centralization increases latency and dependency risk; local allocations may overshoot global limits. State the allowed error bound and reconciliation strategy.

### 19. Observability
Track allowed/rejected counts by bounded dimensions, remaining quota distribution, limiter backend errors, script latency, key cardinality, and policy version. Sample or aggregate high-cardinality identities. Audit false positives with customer reports and shadow evaluation.

### 20. Policy rollout
Run shadow mode, compare predicted rejects, segment cohorts, publish quota semantics, monitor rejection and business conversion, and provide rollback. Version policies and avoid abrupt resets that grant or revoke large bursts.

### 21. Multi-instance race
Each instance keeps an independent counter, so both see available quota. Use shared atomic state or allocate bounded token leases to instances with an understood overshoot bound.

### 22. Backward clock
Elapsed time becomes negative. Clamp elapsed to zero and do not move the refill baseline backward in a way that grants incorrect tokens later. Prefer monotonic clock locally and test time anomalies.

### 23. Different outage policies
Login should usually retain strong abuse protection, perhaps fail closed or use a local conservative emergency limiter. Public catalogue reads may fail open with cache and global concurrency protection. Explicitly evaluate security, cost, and availability impact.
