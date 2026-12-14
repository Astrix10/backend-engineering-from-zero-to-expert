# Chapter 24 Runnable Lab — task-lease-scheduler

Java 21+ Maven project with JUnit 5 tests. Run `mvn test`.

Leases permit recovery after worker loss. A durable scheduler also needs transactional claiming, retry/backoff, dead-lettering and fencing against stale workers.
