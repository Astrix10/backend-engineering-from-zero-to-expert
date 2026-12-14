# Chapter 15 — Answers and Explanations

## Beginner

### 1. Latency, throughput, concurrency
Latency is duration per operation; throughput is completed operations per time; concurrency is work in flight. They are related but not interchangeable. A system can raise throughput by increasing concurrency while worsening latency.

### 2. Percentiles
Average latency hides long-tail experiences. p95 means 95% of observations are at or below that value; p99 exposes rare but impactful delays. Tail latency matters for user experience and for fan-out calls where the slowest dependency dominates.

### 3. Profiling versus benchmarking
Benchmarking measures performance under a defined workload. Profiling attributes resource use to code paths, allocations, locks, or I/O. Benchmark tells you that a regression exists; profiling helps explain why.

### 4. Big-O
It predicts how cost scales with input size and can expose algorithmic cliffs. Constant factors and hardware matter, but an O(n²) algorithm eventually dominates an O(n log n) alternative at sufficient scale.

### 5. N+1
A collection query followed by one query per row causes excessive round trips. Use fetch joins, projections, batch loading, or query redesign and verify query counts.

## Intermediate

### 6. JMH
Use JMH for JVM microbenchmarks involving warm-up, JIT compilation, forks, measurement iterations, and dead-code controls. It is useful for comparing small code paths, not for simulating an entire production service.

### 7. nanoTime pitfalls
A simple loop may be optimized away, include warm-up/JIT effects, suffer from dead-code elimination, or measure timer/loop overhead. It often lacks forks and statistical rigor. Use JMH and validate with service-level profiling.

### 8. Allocation effects
High allocation rate increases GC work and can create pauses or CPU overhead. Profile allocation hot spots before rewriting code; escape analysis and modern collectors may optimize many short-lived objects.

### 9. Pool saturation
Arrival rate exceeds completion capacity, tasks block on slow dependencies, queue grows, or pool size is too small/too large for resource constraints. Measure active threads, queue wait, rejection, and downstream latency.

### 10. Batch and cache
Batching reduces round trips but can increase memory, latency, and failure blast radius. Caching reduces repeated work but adds invalidation, staleness, memory, and stampede concerns. Evaluate workload and correctness constraints.

## Advanced

### 11. Near saturation
As utilization approaches capacity, queue wait grows nonlinearly and small variance causes large tail latency. Adding more concurrency can worsen contention and downstream overload. Admission control and bounded queues protect latency.

### 12. High p99
Inspect outliers by endpoint, tenant, payload size, dependency, GC pause, lock wait, connection pool, queue delay, and cold path. Use distributed traces and histograms; averages conceal multimodal behavior.

### 13. Cache downside
A cache can add serialization/network hops, lock contention, misses, stampedes, stale reads, and invalidation bugs. A remote cache lookup may be slower than a local indexed query for low-reuse data.

### 14. Index trade-off
Indexes accelerate selected reads and constraints but consume storage and add write amplification, maintenance, and cache pressure. Index column order should match predicates/order and selectivity; validate with query plans.

### 15. Concurrent benchmark
Use JMH groups/state scopes and realistic contention, avoid shared benchmark bottlenecks, control thread count, and measure the operation rather than synchronization in the harness. Also validate with load tests at service level.

## Expert / Staff

### 16. p99 diagnostic
Confirm percentile source and window, segment by route/tenant, correlate traces with queue wait, GC, lock, DB, and downstream timings. Check saturation and burst patterns. Reproduce representative load, isolate bottleneck, then test one mitigation and watch p99 plus error rate.

### 17. Algorithm versus round trips
Estimate both scaling and fixed network cost. A poor algorithm may dominate at large inputs; repeated DB calls may dominate even at small inputs. Profile and inspect query count/plan. Often batching and algorithm improvements are complementary.

### 18. Pooling, batching, async
Pooling reduces setup cost but risks stale state and contention; batching reduces overhead but increases unit size and memory; async increases concurrency and throughput potential but complicates backpressure, ordering, and failure handling. Bound all resources.

### 19. CI performance gates
Use stable dedicated runners, representative benchmarks, repeated runs, noise thresholds, and trend tracking. Gate only high-signal metrics; avoid brittle microsecond thresholds on shared runners. Include allocation and query-count checks where deterministic.

### 20. Communicating evidence
State workload, environment, baseline, method, confidence/variance, bottleneck, before/after percentiles, resource costs, correctness checks, and trade-offs. Separate measured facts from hypotheses.

## Scenario answers

### 21. Allocation/GC
Capture JFR or profiler allocation data, identify dominant allocation sites and object lifetimes, inspect payload copies/boxing/serialization, and optimize the top contributors. Rebenchmark with same load and ensure readability/correctness. Do not pool objects without evidence.

### 22. Cache increases tail
Possible causes include remote cache latency, hot-key contention, stampede on expiry, oversized values, serialization, connection pool saturation, or uneven shard distribution. Segment hit/miss latency and inspect cache server metrics; consider local caching or request coalescing where appropriate.

### 23. Production query slowdown
Production has larger cardinality, skew, stale statistics, different parameter selectivity, missing indexes, lock contention, cache pressure, or different query plans. Capture EXPLAIN/ANALYZE safely, compare data distributions and parameters, and test with production-like scale.
