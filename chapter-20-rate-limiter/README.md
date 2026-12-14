# Chapter 20 — Rate Limiter: Design and Implementation

## Problem statement
Control how frequently a caller may perform an operation. Define identity, quota, time window, burst allowance, response semantics, and whether limits are local or shared across instances.

## Algorithms
- **Fixed window:** counter per interval; simple but boundary bursts can nearly double the intended rate.
- **Sliding log:** record timestamps and remove expired events; accurate but memory/CPU intensive.
- **Sliding window counter:** combine current and previous windows with weighted approximation.
- **Token bucket:** tokens refill at a rate up to capacity; requests consume tokens; supports bounded bursts.
- **Leaky bucket:** queue or smooth output at a configured drain rate; useful for shaping.

## Token bucket model
State: capacity C, refill rate r tokens/second, current tokens T, last-refill time t0. On request at time t:
1. elapsed = max(0, t - t0)
2. T = min(C, T + elapsed*r)
3. t0 = t
4. if T >= cost, consume cost and allow; else reject and compute retry delay.

Use monotonic time for in-process elapsed duration. For distributed storage, define timestamp source and atomic update semantics carefully.

## Identity and policy
Choose key (user, API key, tenant, IP, route, or composite). Apply layered limits for abuse protection and fairness. Avoid unbounded cardinality and spoofable identity. Define cost per operation for expensive endpoints.

## Distributed enforcement
A local limiter is fast but each instance has its own quota. Shared Redis/database state can enforce a global quota but introduces network latency and atomicity requirements. Use a Lua script or atomic server-side operation for read/refill/consume; do not split it into multiple round trips.

## HTTP contract
Return 429 with stable error code and optionally Retry-After. Distinguish user quota from global overload. Ensure rejected requests do not consume tokens unless policy says otherwise.

## Lab / acceptance criteria
Implement token bucket with injected time source, deterministic unit tests, concurrent tests, and Redis-backed atomic implementation. Test burst, refill, clock behavior, multi-instance consistency, key expiry, and Redis outage policy. Explain fail-open versus fail-closed trade-offs.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [token-bucket-limiter Maven project](labs/token-bucket-limiter/README.md) — Java 21+ source and JUnit 5 tests.
