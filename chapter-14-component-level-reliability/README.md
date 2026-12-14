# Chapter 14 — Component-Level Reliability

## Outcomes
Design resilient components with explicit timeouts, bounded retries, bulkheads, circuit breakers, fallbacks, idempotency, and failure observability. Focus on local component behavior and its dependencies.

## Reliability principles
- Every remote dependency call needs a timeout and a defined failure policy.
- Retry only transient failures, with bounded attempts, exponential backoff, jitter, and a retry budget.
- Never retry non-idempotent operations without an idempotency contract.
- Bulkheads isolate resource pools so one dependency cannot consume all capacity.
- Circuit breakers stop repeated calls to a failing dependency and allow controlled recovery.
- Fallbacks must preserve business correctness; returning fake success is dangerous.
- Degradation should be explicit and observable.

## Failure taxonomy
Classify failures as validation/business rejection, authentication/authorization, transient transport, rate limit, timeout/unknown outcome, dependency unavailable, and permanent configuration/programming error. Retry policy depends on category.

## Resilience design checklist
1. Set connection, read, and overall deadlines.
2. Propagate deadlines rather than allowing nested calls to exceed caller budget.
3. Bound concurrency and queues.
4. Retry only safe operations and honor Retry-After where applicable.
5. Use circuit breakers and bulkheads for isolation.
6. Define fallback semantics and stale-data tolerance.
7. Emit metrics for attempts, timeouts, saturation, open circuits, and fallback use.
8. Test failure modes, not only happy paths.

## Lab
Build a shipping-quote adapter with timeout, bounded retry for transient failures, circuit breaker, bulkhead, and cached quote fallback. Demonstrate that a provider outage cannot exhaust the request executor and that fallback is labeled stale.

## Acceptance criteria
- Timeout budget is end-to-end and bounded.
- Retries cannot multiply load without limit.
- Unknown outcomes are reconciled rather than blindly repeated.
- Fallbacks do not violate domain invariants.
- Reliability mechanisms have metrics and tests.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [retry-policy Maven project](labs/retry-policy/README.md) — Java 21+ source and JUnit 5 tests.
