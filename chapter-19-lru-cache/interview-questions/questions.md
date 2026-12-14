# Chapter 19 — Interview Questions: LRU Cache

## Beginner
1. Define least recently used eviction.
2. Why is a HashMap alone insufficient?
3. Why use a doubly linked list?
4. What is the time and space complexity?
5. What should get do to recency order?

## Intermediate
6. Walk through put for an existing key and a new key.
7. Why are sentinel nodes useful?
8. What invariants must always hold between map and list?
9. How do you test eviction order?
10. How would you make the cache thread-safe?

## Advanced
11. Why is ConcurrentHashMap plus a normal linked list incorrect?
12. How would you add TTL without making get O(n)?
13. How would weighted capacity change eviction?
14. How do hash collisions affect complexity?
15. Compare a custom implementation with LinkedHashMap.

## Expert / Staff
16. Design a high-throughput concurrent LRU cache and explain trade-offs.
17. How do you prevent cache stampede on a miss?
18. How would you add admission control to resist scan pollution?
19. What metrics would you expose and how would you avoid metric contention?
20. How would you validate performance claims?

## Scenarios
21. A cache returns stale values after updates. Which invariants and operations do you inspect?
22. A concurrent test occasionally corrupts list pointers. Diagnose the likely race.
23. A workload has a sequential scan that evicts the entire hot set. Propose alternatives.
