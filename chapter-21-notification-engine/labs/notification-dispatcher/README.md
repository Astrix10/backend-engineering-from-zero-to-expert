# Chapter 21 Runnable Lab — notification-dispatcher

Java 21+ Maven project with JUnit 5 tests. Run `mvn test`.

A channel registry and idempotency key prevent duplicate dispatch within this process; durable idempotency and delivery state belong in persistent storage.

## Senior engineering review

See [ENGINEERING-REVIEW.md](ENGINEERING-REVIEW.md) for design invariants, interaction diagrams, test matrix, production trade-offs, and SDE-2/SDE-3 interview extensions.
