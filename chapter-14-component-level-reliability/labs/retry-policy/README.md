# Chapter 14 Runnable Lab — retry-policy

Java 21+ Maven project with JUnit 5 tests. Run `mvn test`.

Retry delay calculation is bounded and separate from execution; production callers must add jitter, deadlines, retryable-error classification and idempotency.
