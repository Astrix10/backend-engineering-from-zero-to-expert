# Chapter 15 — Performance-Aware Design

## Outcomes
Make design decisions using workload evidence, understand latency and throughput, avoid common JVM/database bottlenecks, and optimize without sacrificing correctness.

## Performance model
- Latency: time for one operation; inspect percentiles, not only averages.
- Throughput: completed operations per unit time.
- Concurrency: simultaneous in-flight work.
- Queueing: waiting work grows rapidly near saturation.
- Allocation and GC: object churn can dominate CPU and tail latency.
- Contention: locks and hot data serialize work.
- I/O: database, network, and disk often dominate application code.

## Measurement workflow
1. Define user-visible SLO and representative workload.
2. Establish baseline with warm-up and repeatable data.
3. Profile CPU, allocation, locks, threads, SQL, and network.
4. Identify the dominant bottleneck.
5. Change one variable and benchmark again.
6. Verify correctness and tail latency under load.
7. Record environment, JVM flags, data shape, and results.

## Java-specific considerations
- Avoid premature object pooling; modern JVM allocation is efficient.
- Use JMH for microbenchmarks, not ad-hoc nanoTime loops.
- Watch boxing, excessive allocations, regex compilation, and accidental copying.
- Use appropriate data structures and algorithmic complexity.
- Batch database operations where it preserves semantics.
- Avoid N+1 queries and unbounded result materialization.
- Tune pools from measurements and downstream capacity.

## Lab
Benchmark two implementations of a product lookup and price calculation. Measure throughput, p50/p95/p99, allocation rate, and CPU. Then inspect SQL query count and test with realistic cardinality. Explain why microbenchmark results may not predict service performance.

## Acceptance criteria
- Baseline and workload are documented.
- Optimization is supported by profiling evidence.
- Correctness and concurrency tests remain green.
- p95/p99 and resource costs are measured.
- No benchmark result is presented without environment details.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [bounded-cache Maven project](labs/bounded-cache/README.md) — Java 21+ source and JUnit 5 tests.
