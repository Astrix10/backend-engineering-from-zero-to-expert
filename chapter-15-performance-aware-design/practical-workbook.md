# Chapter 15 — Practical Workbook: Performance-Aware Design

## Case study
Product catalog endpoint with measurable latency objective and high read volume.

## Implementation tasks
Define workload and p95/p99 objectives; measure baseline; identify algorithmic, allocation or query bottlenecks; optimize only measured hot paths; benchmark again. Consider bounded caching, batching and invalidation costs.

## UML and behavioral model
Show API → cache → query service → repository; include hit/miss and update/invalidation flows. Document stale-data tolerance and cache stampede mitigation.

## Acceptance criteria
Benchmark is reproducible; optimization is evidence-led; memory and invalidation costs are considered; cache is bounded; correctness tests pass before and after.

## Required engineering deliverables
- Java 21+ implementation with Javadoc on public APIs and non-obvious invariants.
- JUnit 5 tests for success, boundary, invalid input and failure behavior.
- A design note with assumptions, alternatives, complexity and trade-offs.
- A runnable Maven build where the chapter is implementation-oriented.
- A short interview walkthrough that explains the design from requirements to tests.

## Review prompts
1. Which invariants must always hold, and who owns them?
2. What happens when a dependency fails or a request is duplicated?
3. What changes when the component becomes concurrent or persistent?
4. Which abstraction is essential, and which would be premature?
5. How would you test the most dangerous edge case deterministically?