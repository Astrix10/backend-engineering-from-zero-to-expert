# Chapter 19 — Answers and Explanations: LRU Cache

### 1. LRU
Evict the entry whose last successful access/update is oldest. It assumes recent use predicts future use.

### 2. HashMap alone
A map provides lookup but does not efficiently identify the least-recently-used entry. Scanning all entries to find the oldest is O(n).

### 3. Doubly linked list
It supports O(1) unlink and insertion when a node reference is known. A singly linked list cannot remove an arbitrary known node in O(1) without its predecessor.

### 4. Complexity
Expected O(1) get and put, O(capacity) space. Hash-table operations are expected constant time; list pointer changes are worst-case constant time.

### 5. get recency
If the key exists, move its node to MRU position. A miss does not change recency unless the contract explicitly defines otherwise.

### 6. put cases
Existing key: replace value and move node to head. New key: allocate node, insert in map and at head; if size exceeds capacity, remove tail predecessor and delete its key from map.

### 7. Sentinels
Sentinel head/tail eliminate null checks for empty, singleton, and boundary operations. They simplify pointer manipulation and reduce special-case bugs.

### 8. Invariants
Every map entry points to exactly one list node; every real list node appears exactly once in the map; list links are bidirectionally consistent; size matches map size; head is MRU and tail predecessor is LRU.

### 9. Eviction tests
Insert A, B, C; access A; insert D at capacity three; assert B is evicted. Also test updating existing key refreshes recency and misses do not refresh anything.

### 10. Thread safety
Use one lock around compound map/list mutations as a simple correct baseline. Reads that update recency are writes. A read-only peek could have separate semantics, but then document it.

### 11. ConcurrentHashMap plus list
A cache operation changes both structures. Another thread can observe map insertion before list insertion or unlink while another thread moves the same node. Thread-safe individual map methods do not make the compound invariant atomic.

### 12. TTL
Use an expiration timestamp per entry and lazy expiration on access, plus a priority queue/timing wheel for proactive cleanup. A priority queue requires stale-entry handling or indexed updates; a background sweeper can bound cleanup cost. Inject Clock for tests.

### 13. Weighted capacity
Track total weight and evict repeatedly until within budget. Updating an entry requires adjusting its old/new weight. Weight calculation must be stable and the eviction loop can remove multiple entries.

### 14. Hash collisions
Expected lookup is O(1), but pathological collisions degrade performance. Modern Java HashMap can treeify heavily collided buckets under conditions, improving worst-case bucket lookup, but adversarial keys and resizing still matter.

### 15. LinkedHashMap
LinkedHashMap in access-order mode already maintains access ordering and is simpler, often the best production choice. A custom implementation is useful for learning, custom eviction semantics, instrumentation, or concurrency policy not directly supported.

### 16. Concurrent high-throughput design
A global lock is simplest and preserves exact global LRU but serializes all operations. Segmented caches reduce contention but provide approximate per-segment LRU and uneven capacity. A high-throughput design may use sampled/approximate recency or a policy like Caffeine's admission/eviction strategy. State the consistency and eviction approximation explicitly.

### 17. Stampede
Use per-key request coalescing/single-flight so one loader fetches while others await the result. Bound waiters and loader concurrency, propagate failures, and avoid holding the global cache lock during I/O.

### 18. Admission control
Do not admit every one-time scan item. Use frequency estimates or a windowed admission policy to compare a candidate with an eviction victim. TinyLFU-style frequency sketches are one established approach; explain added metadata and approximation.

### 19. Metrics
Expose hit/miss, evictions, size/weight, load duration, and load failures. Prefer striped counters or LongAdder for high-contention statistics and avoid unbounded labels such as raw cache keys.

### 20. Performance validation
Use JMH with realistic hit ratios, key distributions, value sizes, concurrency, warm-up, and GC profiling. Also run service-level load tests and measure p95/p99. Compare against standard libraries.

### 21. Stale values
Inspect update invalidation, replacement of existing nodes, map/list identity, and concurrent ordering. Clarify whether cache is authoritative or derived and define write-through/write-behind/invalidation semantics. Add a test where update races with get/load.

### 22. Pointer corruption
List mutations are not synchronized as one critical section. Protect node links and map changes with a common lock or use a proven concurrent cache. Capture thread dumps and use stress tests, but fix the invariant rather than adding isolated volatile fields.

### 23. Scan pollution
Use admission policies, segmented LRU, frequency-aware eviction, or separate caches for scan-heavy and hot workloads. Exact LRU admits every scan key and can evict valuable entries.
