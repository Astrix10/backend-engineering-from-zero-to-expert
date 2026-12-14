# Engineering Review — Bounded Cache

## Contract
The cache has a strict maximum entry count and a documented eviction policy. Define null handling, thread-safety, expiration, loading behavior, and whether a cache miss is distinguishable from a stored null.

## Operations
```mermaid
sequenceDiagram
    participant C as Caller
    participant Cache
    C->>Cache: get(key)
    alt hit
      Cache->>Cache: promote entry
      Cache-->>C: value
    else miss
      Cache-->>C: miss
    end
    C->>Cache: put(key, value)
    Cache->>Cache: insert/update and evict if over capacity
```

## Test matrix
Capacity one, eviction order, read promotion, update promotion, repeated misses, null policy, concurrent get/put, and bounded size under stress.

## Senior-level review
Measure hit ratio and p95/p99 latency before adding caching. Define TTL and invalidation strategy; prevent cache stampedes with single-flight loading; consider weighted capacity for variable-sized values. A synchronized cache can serialize hot-key traffic. Benchmark with realistic key distributions and warm-up.

## Interview extensions
Compare LRU, LFU, FIFO, and TinyLFU; explain cache-aside vs write-through; solve stampede and stale-data problems.
