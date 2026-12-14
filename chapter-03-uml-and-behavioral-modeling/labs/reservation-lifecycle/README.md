# Chapter 03 Runnable Lab — reservation-lifecycle

Java 21+ Maven project demonstrating the chapter's core design problem with focused production-style code and JUnit 5 tests.

## Run

```bash
mvn test
```

## Design focus
Explicit lifecycle states, legal transitions, and rejection of invalid state changes.

Public types and non-obvious behavior are documented with Javadoc. Extend with persistence/concurrency adapters only after defining the relevant invariants.
