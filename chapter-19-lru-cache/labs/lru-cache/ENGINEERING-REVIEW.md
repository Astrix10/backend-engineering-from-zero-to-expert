# Engineering Review — LRU Cache

## Data structure and complexity
A hash map provides O(1) average key lookup; a doubly linked list maintains recency. Most recently used entries sit at the head; least recently used entries sit at the tail. Get and put must update both structures consistently.

## Structure
```mermaid
classDiagram
    class LruCache {
      -Map index
      -Node head
      -Node tail
      +get(key) value
      +put(key,value)
      +size() int
    }
    class Node {
      +key
      +value
      +prev
      +next
    }
    LruCache --> Node
```

## Test matrix
Capacity one, hit promotion, update promotion, least-recent eviction, repeated overwrite, null policy, concurrent operations, and long randomized operation sequences compared with a reference LinkedHashMap model.

## Senior-level review
The current synchronized implementation is safe within one process but serializes all operations. Define whether null values are supported; if not, document that null from get means miss. Consider weighted size, TTL, statistics, and admission policy. Benchmark before replacing the simple synchronized design with segmented/concurrent structures.

## Interview extensions
Implement the map/list invariants; prove O(1) average operations; compare LinkedHashMap access-order mode; discuss cache stampede and distributed cache consistency.
