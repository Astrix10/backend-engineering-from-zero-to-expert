# Chapter 19 — LRU Cache: Design and Implementation

## Problem statement
Implement a fixed-capacity in-memory cache with O(1) average get and put. When capacity is exceeded, evict the least recently used entry. A successful get and an update both make the key most recently used.

## Requirements to clarify
- Positive capacity; behavior for zero/negative capacity.
- Whether null keys/values are allowed.
- Whether get mutates recency.
- Whether put existing key updates value and recency.
- Thread-safety expectations.
- Whether eviction callbacks, TTL, metrics, or weighted capacity are in scope.

## Core design
Use a HashMap<K, Node<K,V>> for O(1) lookup and a doubly linked list for recency order. Head is most-recent; tail is least-recent. A node stores key, value, previous, and next. Sentinel head/tail nodes simplify edge cases.

### Operations
- get(k): map lookup; if found, unlink node and insert after head.
- put(k,v): update and move existing node; otherwise create node, add after head, and if over capacity remove tail predecessor from list and map.
- remove(node): reconnect neighbors and clear links.
- addAfterHead(node): splice node into MRU position.

## Complexity
Expected O(1) get/put/remove with a hash map and doubly linked list; O(capacity) space. Hash collisions can affect worst-case behavior, and memory overhead per node is non-trivial.

## Thread safety
The map and list must change atomically as one invariant. Synchronizing individual map operations is insufficient. A single lock is a correct baseline; sharding introduces more complex global eviction semantics. ConcurrentHashMap plus an unsynchronized list is not safe.

## Extensions
TTL needs expiration semantics and a time source; weighted capacity needs accounting; admission policies may prevent scan pollution; statistics should avoid high contention. These are separate requirements, not free additions.

## Lab / acceptance criteria
Implement Java 21+ LRU cache with generic key/value types, sentinels, unit tests for recency and eviction, capacity edge cases, randomized reference-model tests, and a concurrent version. Benchmark against a simple synchronized LinkedHashMap baseline using JMH. Explain why average O(1) does not guarantee low tail latency.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [lru-cache Maven project](labs/lru-cache/README.md) — Java 21+ source and JUnit 5 tests.
