# Chapter 11 — Interview Questions: Concurrency and Thread Safety

## Beginner
1. What is a race condition?
2. What is the difference between atomicity and visibility?
3. Why is volatile not enough for counter increments?
4. What does synchronized guarantee?
5. What is a happens-before relationship?

## Intermediate
6. Compare synchronized, ReentrantLock, and AtomicInteger.
7. Explain check-then-act and read-modify-write races.
8. When should ConcurrentHashMap be used?
9. How do ExecutorService and BlockingQueue help control concurrency?
10. How should interruption be handled?

## Advanced
11. Explain deadlock, livelock, and starvation with prevention strategies.
12. Why is double-checked locking unsafe without volatile?
13. How do immutable objects simplify concurrent design?
14. What are the risks of calling external callbacks while holding a lock?
15. How do you test a race condition deterministically?

## Expert / Staff
16. Design a concurrent inventory reservation API that prevents overselling.
17. A service has latency spikes after introducing parallel processing. How do you diagnose it?
18. How do you select pool size and queue capacity for mixed CPU and I/O workloads?
19. Explain safe publication and constructor escape.
20. How would you review a class that uses several locks and mutable caches?

## Scenarios
21. Two threads both read balance=100 and withdraw 80. Explain the failure and a correct design.
22. A CompletableFuture chain silently loses errors. What should be inspected?
23. A scheduled task overlaps with its previous execution and corrupts state. Propose fixes.
