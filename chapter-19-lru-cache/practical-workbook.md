# Chapter 19 — Practical Workbook: LRU Cache

## Case study
Implement a generic fixed-capacity LRU cache with expected O(1) get and put.

## Implementation tasks
Use HashMap plus doubly linked list with sentinel nodes. Define capacity and null semantics, recency updates, update behavior, eviction callback policy and thread-safety expectations. Test with deterministic and randomized reference-model tests; add synchronized baseline and JMH plan.

## UML and behavioral model
Class model: LruCache owns map and sentinel list; Node has key/value/prev/next. Sequence get moves node to MRU; put inserts or updates; overflow evicts LRU tail predecessor.

## Acceptance criteria
Map/list invariant always holds; get/put are expected O(1); capacity is enforced; tests cover recency, update, eviction, boundaries and concurrent access policy; complexity and memory overhead are explained.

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