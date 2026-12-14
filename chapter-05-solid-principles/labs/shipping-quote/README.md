# Chapter 05 Runnable Lab — shipping-quote

Java 21+ Maven project demonstrating the chapter's core design problem with focused production-style code and JUnit 5 tests.

## Run

```bash
mvn test
```

## Design focus
Dependency inversion and an interchangeable shipping-rate policy; the service validates inputs without knowing pricing rules.

Public types and non-obvious behavior are documented with Javadoc. Extend with persistence/concurrency adapters only after defining the relevant invariants.
