# Chapter 14 — Answers and Explanations

## Beginner

### 1. Timeout
Without a timeout, a dependency can hold threads, connections, and memory indefinitely. Set connect, response, and total deadlines based on the caller's latency budget. A timeout is a failure boundary, not a guarantee that the remote side stopped processing.

### 2. Safe retries
Retry transient failures such as selected connection resets, 503, or 429 after the specified delay, provided the operation is idempotent or protected by an idempotency key. Do not retry validation errors, authorization failures, or permanent configuration errors.

### 3. Backoff and jitter
Exponential backoff increases delay after each failed attempt; jitter randomizes it so clients do not retry in synchronized waves. Cap delay and attempts and enforce an overall deadline.

### 4. Circuit breaker
It tracks failures and temporarily rejects calls when a dependency is likely unhealthy. After a cool-down it permits limited probes (half-open) and closes again on recovery. It protects local resources; it does not repair the dependency.

### 5. Fallback danger
A fallback supplies an alternate result or behavior, such as cached data. It can mislead users or violate invariants if it pretends stale/partial data is current. Expose degraded status and use only business-approved fallbacks.

## Intermediate

### 6. Mechanism comparison
Timeout bounds waiting; retry repeats an operation; bulkhead isolates capacity; circuit breaker suppresses calls to a failing dependency. They solve different failure modes and are often combined with explicit ordering and budgets.

### 7. Retry storms
Use bounded attempts, exponential backoff with jitter, retry budgets, circuit breakers, and admission control. Avoid retries at every layer because three attempts at three layers can multiply to 27 downstream calls.

### 8. 429
Honor Retry-After when present, apply caller-level rate control, and avoid immediate synchronized retries. If the deadline cannot accommodate the delay, return a rate-limit response or defer work.

### 9. Unknown outcome
The caller timed out but the remote operation may have completed. Treat it differently from a definite failure. Query by operation/idempotency key or reconcile provider status before issuing a new effect.

### 10. Degraded behavior
Expose explicit status such as stale quote, partial results, or unavailable feature. Include freshness and source metadata where useful. Emit metrics and logs so operators can distinguish healthy responses from fallbacks.

## Advanced

### 11. Deadline propagation
Give the request a total deadline and pass remaining time to each downstream call. Do not assign every nested call a fresh full timeout. Stop retries when remaining budget is insufficient.

### 12. Bulkheads
Use separate bounded executors, semaphores, and connection pools for critical dependencies or workloads. A slow provider then consumes only its allocated capacity. Configure queue limits and rejection behavior to avoid merely moving the backlog.

### 13. Cached fallback
Safe when the business accepts bounded staleness and the response indicates freshness. Examples may include product descriptions; current account balance or a final payment result usually cannot silently use stale data. Define max age and invalidation policy.

### 14. Combining mechanisms
A common policy is timeout per attempt, limited retry for safe transient failures, breaker around the dependency, and bulkhead around its resource use. Ensure retries count toward breaker metrics and do not bypass the bulkhead. Exact composition depends on library semantics.

### 15. Outage tests
Use a controllable fake server or fault-injection proxy to simulate latency, connection reset, 429, 500, and prolonged outage. Assert bounded latency, bounded concurrency, correct fallback, breaker transitions, and recovery.

## Expert / Staff

### 16. Checkout
Inventory reservation is idempotent and time-bounded; payment authorization uses provider idempotency and unknown-outcome reconciliation; shipping quote can perhaps use a bounded-stale cache if policy allows. Keep each dependency isolated, persist workflow state, and compensate or expire reservations. Do not report order success until required business conditions are met.

### 17. Tail latency
Measure per-attempt latency, queue wait, retry count, and p95/p99. Reduce retries for latency-sensitive synchronous paths, tighten deadlines, use hedging only when safe and capacity permits, and isolate slow dependencies. Optimize the end-to-end budget, not only average latency.

### 18. Retry budgets
Set a maximum retry amplification ratio or retry token budget at a shared boundary. Avoid independent unbounded policies in gateway, service, and SDK. Propagate attempt metadata and monitor original versus retry traffic.

### 19. Read/write/job policies
Reads may tolerate retries and stale cache depending on semantics. Writes require idempotency and unknown-outcome handling. Async jobs can use longer backoff and durable retry queues, but need poison-message limits, deduplication, and dead-letter review.

### 20. Dependency versus local exhaustion
Correlate downstream latency/errors with local thread pool, queue, connection pool, CPU, GC, and lock metrics. A dependency can be healthy while local saturation causes timeouts. Use tracing and resource-specific telemetry.

## Scenario answers

### 21. Payment timeout
Do not blindly submit a second charge. Mark the attempt outcome unknown, query the provider using the stable idempotency/reference key, process webhooks, or reconcile later. Return a pending state and only retry after proving no charge occurred or reusing the same provider idempotency key.

### 22. Thread exhaustion
Set strict downstream timeouts, isolate calls in a bounded bulkhead, cap queue size, and reject/degrade quickly when saturated. Use async I/O if appropriate, but still bound in-flight requests. Protect critical endpoints with separate capacity.

### 23. Stale price
Use only if product policy explicitly permits 20-minute staleness, the price is labeled with timestamp, and checkout revalidates before commitment. If price is legally or contractually binding in real time, fail closed or ask the user to retry rather than silently charge stale value.
