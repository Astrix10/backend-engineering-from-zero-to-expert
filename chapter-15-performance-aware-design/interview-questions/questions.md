# Chapter 15 — Interview Questions: Performance-Aware Design

## Beginner
1. Differentiate latency, throughput, and concurrency.
2. Why are p95 and p99 important?
3. What is the difference between profiling and benchmarking?
4. Why is Big-O analysis still important?
5. What is the N+1 query problem?

## Intermediate
6. When should JMH be used?
7. Why are ad-hoc nanoTime benchmarks misleading?
8. How can object allocation affect latency?
9. What causes thread-pool saturation?
10. How do batching and caching change performance trade-offs?

## Advanced
11. Explain queueing behavior near saturation.
12. How do you diagnose high p99 with normal average latency?
13. When can caching make a system slower or less correct?
14. How do database indexes affect write performance?
15. How do you benchmark concurrent code without measuring the harness?

## Expert / Staff
16. A service meets throughput targets but misses p99 SLO. Create a diagnostic plan.
17. How do you choose between optimizing algorithmic complexity and reducing database round trips?
18. Explain the trade-offs of pooling, batching, and asynchronous execution.
19. How would you design performance regression gates in CI?
20. How do you communicate performance evidence to an architecture review?

## Scenarios
21. A Java endpoint allocates millions of short-lived objects and triggers frequent GC. How do you proceed?
22. A cache reduces database load but increases tail latency. What might be happening?
23. A query is fast on a small test dataset but slow in production. Diagnose likely causes.
