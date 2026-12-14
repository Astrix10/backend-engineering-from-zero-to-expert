# Chapter 11 — Answers and Explanations

## Beginner

### 1. Race condition
A race occurs when correctness depends on timing or interleaving of concurrent operations. Two requests can both observe available stock and both decrement it, producing an invalid negative value. Identify shared state and the invariant before choosing a synchronization primitive.

### 2. Atomicity versus visibility
Atomicity means an operation appears indivisible. Visibility means a write by one thread is observable by another. A volatile field provides visibility and ordering for that variable but does not make compound read-modify-write sequences atomic.

### 3. Volatile counter
counter++ consists conceptually of read, increment, and write. Two threads can read the same value and overwrite each other's update. Use AtomicInteger.incrementAndGet, a lock, or a LongAdder for high-contention statistics where exact instantaneous reads are not required.

### 4. synchronized
It provides mutual exclusion for a monitor and establishes happens-before from unlock to a later lock of the same monitor. It also provides visibility for protected state when all accesses follow the same locking discipline.

### 5. Happens-before
It is a Java Memory Model ordering guarantee: if A happens-before B, effects of A are visible to B. It is established by synchronization actions such as monitor release/acquire, volatile write/read, thread start, and successful join.

## Intermediate

### 6. synchronized, ReentrantLock, AtomicInteger
synchronized is simple, lexical, and automatically releases on scope exit. ReentrantLock offers timed/interruptible acquisition and optional fairness/conditions but requires finally-unlock discipline. AtomicInteger provides lock-free atomic operations on one integer, not multi-field invariants.

### 7. Check-then-act
The gap between checking a condition and acting allows another thread to change the state. Protect both steps with one lock, use an atomic compare-and-set loop, or rely on a database conditional update. A thread-safe collection does not make a compound workflow atomic.

### 8. ConcurrentHashMap
Use it for concurrent access to key/value mappings and atomic per-key operations such as compute. It does not make mutable values thread-safe, nor does it provide atomicity across multiple keys and external resources.

### 9. ExecutorService and BlockingQueue
Executors separate task submission from execution and bound concurrency when configured with bounded pools and queues. BlockingQueue safely transfers work between producers and consumers and provides backpressure when bounded. Choose rejection behavior deliberately.

### 10. Interruption
Treat interruption as a cooperative cancellation signal. Propagate InterruptedException when the method can; otherwise restore the flag with Thread.currentThread().interrupt() and exit or clean up. Do not swallow it or continue expensive work unknowingly.

## Advanced

### 11. Deadlock, livelock, starvation
Deadlock is a cycle of threads waiting for locks; prevent with global lock ordering, timeouts, and smaller critical sections. Livelock is active retry without progress; use randomized backoff or coordination. Starvation is indefinite denial of resources; consider fairness and bounded work.

### 12. Double-checked locking
Without volatile, instruction reordering can expose a reference before construction is visible. The standard pattern requires a volatile field and synchronized initialization. Prefer initialization-on-demand holder or enum singleton when appropriate.

### 13. Immutability
Immutable state cannot be concurrently modified after safe publication, eliminating many races and lock requirements. Defensive copies are needed for mutable inputs/outputs; final references alone do not make referenced objects immutable.

### 14. Callbacks under locks
Unknown code may block, re-enter, acquire locks in a different order, or call back into the object, causing deadlocks and latency amplification. Capture required state under lock, release it, then invoke callbacks.

### 15. Deterministic race tests
Use CountDownLatch, CyclicBarrier, Phaser, or controlled executors to align operations at the race window. Assert invariant violations, use bounded timeouts, and repeat under varied schedules. Thread.sleep is not a synchronization strategy.

## Expert / Staff

### 16. Inventory reservation
Expose reserve(sku, quantity, requestId). Protect stock with a transaction and conditional update such as available >= requested, or serialize per SKU with a lock if the component is in-memory. Persist reservation identity for idempotency. For distributed instances, a JVM lock is insufficient; database atomicity or a coordination mechanism is required.

### 17. Parallelism latency spikes
Inspect queue wait time, active threads, saturation, context switching, GC, downstream latency, lock contention, and tail latency. Parallelism can amplify downstream load and create queueing. Compare bounded concurrency, bulkheads, and sequential baseline using representative load.

### 18. Pool and queue sizing
CPU-bound pools often start near available processors; blocking workloads require measured concurrency and downstream limits. Use bounded queues, rejection/backpressure, timeouts, and metrics. Little's Law (L = λW) helps relate throughput, latency, and in-flight work but does not replace load testing.

### 19. Safe publication and constructor escape
Publish references through final fields with proper construction, volatile, synchronization, static initialization, or concurrent collections. Do not register listeners, start threads, or call overridable methods from constructors if they can expose partially initialized this.

### 20. Reviewing multiple locks
Map every invariant to the lock(s) protecting it; check consistent lock order, reentrancy, callback behavior, lock scope, exception paths, and lifecycle. Consider reducing shared mutable state or replacing complex lock protocols with immutable snapshots or a single-threaded owner.

## Scenario answers

### 21. Concurrent withdrawals
Both threads can read 100 and independently decide 80 is available, then both write 20 or otherwise lose an update. Use a synchronized account method, atomic compare-and-set over a correctly modeled balance, or a transactional conditional database update. Validate non-negative balance in the same atomic operation.

### 22. CompletableFuture error loss
Inspect exceptional completion, use of exceptionally/handle/whenComplete, executor rejection, and whether returned stages are ignored. thenApply does not flatten nested futures; thenCompose does. Log and propagate failures at a defined boundary, and avoid fire-and-forget chains for critical work.

### 23. Overlapping scheduled task
Use a single-thread scheduler or explicit non-overlap guard, define misfire behavior, and make the task idempotent. If multiple service instances run it, use a distributed lease/lock or durable scheduler coordination; local synchronization alone is not enough.
