# Chapter 14 Runnable Lab — retry-policy

Java 21+ Maven project with JUnit 5 tests. Run `mvn test`.

Retry delay calculation is bounded and separate from execution; production callers must add jitter, deadlines, retryable-error classification and idempotency.

## Senior engineering review

See [ENGINEERING-REVIEW.md](ENGINEERING-REVIEW.md) for design invariants, interaction diagrams, test matrix, production trade-offs, and SDE-2/SDE-3 interview extensions.
