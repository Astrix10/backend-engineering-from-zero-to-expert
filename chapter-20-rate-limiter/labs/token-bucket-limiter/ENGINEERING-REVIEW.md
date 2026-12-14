# Engineering Review — Token Bucket Rate Limiter

## Algorithm
The bucket stores up to capacity tokens and refills at a configured rate. Each accepted request consumes one token. Refill must be capped at capacity. The time source must not move backward; a monotonic ticker is preferable to wall-clock time for elapsed durations.

## State transition
```mermaid
flowchart TD
    A[Request arrives] --> B[Compute elapsed time]
    B --> C[Refill tokens up to capacity]
    C --> D{At least one token?}
    D -- Yes --> E[Consume token and allow]
    D -- No --> F[Reject or return retry-after]
```

## Test matrix
Initial capacity, empty bucket rejection, partial refill, full refill cap, fractional tokens, clock moving backward, very large elapsed time, invalid rate/capacity, and concurrent acquisition. Avoid sleep-based tests.

## Senior-level review
Use monotonic time (System.nanoTime via an injected ticker) rather than Instant/Clock for production elapsed-time measurement. Define precision and overflow behavior. A synchronized bucket is process-local; a distributed limiter needs atomic shared state (e.g., Redis Lua/script) or a gateway-level enforcement point. Decide fail-open vs fail-closed behavior when the shared store is unavailable.

## Interview extensions
Compare token bucket, leaky bucket, fixed window, and sliding window; return Retry-After; design per-user and per-tenant quotas; discuss distributed clock and atomicity.
