# Engineering Review — Retry Policy

## Retry contract
Retries are bounded by attempt count and total deadline. Backoff must be capped and jittered to avoid synchronized retry storms. Retry only failures that are plausibly transient and operations that are safe to repeat.

## Timing model
```mermaid
sequenceDiagram
    participant C as Client
    participant R as RetryPolicy
    participant D as Dependency
    C->>R: execute(operation, deadline)
    loop until success or retry budget exhausted
      R->>D: invoke attempt
      alt transient failure and budget remains
        D-->>R: retryable failure
        R->>R: compute capped backoff + jitter
      else success or permanent failure
        D-->>R: result/failure
      end
    end
    R-->>C: result or terminal error
```

## Test matrix
First-attempt success, transient then success, permanent failure, max attempts, deadline exhaustion, backoff cap, jitter bounds with injected randomness, interruption/cancellation, and exception classification.

## Senior-level review
A delay calculator is not a complete retry executor. Inject clock, sleeper, and random source for deterministic tests. Respect Retry-After where applicable; propagate cancellation; expose attempt metrics. Combine with circuit breaker and bulkhead rather than retrying an unhealthy dependency indefinitely.

## Interview extensions
Calculate worst-case latency; explain retry amplification; distinguish timeout from deadline; design retry budgets and idempotent writes.
