# Chapter 17 Runnable Lab — unit-of-work

Java 21+ Maven example with JUnit 5 tests. Run `mvn test`.

Unit of Work stages writes and hands atomicity to a transaction-aware committer; it does not itself provide database isolation.

## Senior engineering review

See [ENGINEERING-REVIEW.md](ENGINEERING-REVIEW.md) for design invariants, interaction diagrams, test matrix, production trade-offs, and SDE-2/SDE-3 interview extensions.
