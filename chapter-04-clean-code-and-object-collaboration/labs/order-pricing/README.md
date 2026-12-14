# Chapter 04 Runnable Lab — order-pricing

Java 21+ Maven project demonstrating the chapter's core design problem with focused production-style code and JUnit 5 tests.

## Run

```bash
mvn test
```

## Design focus
Small cohesive responsibilities, validated line values, and calculation delegated to the line object.

Public types and non-obvious behavior are documented with Javadoc. Extend with persistence/concurrency adapters only after defining the relevant invariants.
