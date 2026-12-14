# Engineering Review — Safe Refactoring Example

## Refactoring discipline
Preserve observable behavior while changing structure. Characterize legacy behavior first, including surprising rounding and invalid-input semantics. Separate behavior changes from structural changes so regressions are diagnosable.

## Safe sequence
```mermaid
flowchart TD
    A[Capture current behavior] --> B[Add characterization tests]
    B --> C[Make one structural change]
    C --> D[Run focused tests]
    D --> E{Behavior preserved?}
    E -- Yes --> F[Review design and repeat]
    E -- No --> G[Revert or diagnose]
    G --> C
    F --> H[Run full suite and benchmark]
```

## Test matrix
Golden-master examples, rounding boundaries, null/invalid input, large values, legacy exceptions, and differential tests comparing old and new implementations.

## Senior-level review
Refactoring is not permission to silently alter business rules. Use small commits, static analysis, coverage of risky branches, and feature flags for high-risk migrations. Add benchmarks when performance is part of the contract. Document intentional behavior changes separately.

## Interview extensions
Describe a strangler refactor; explain characterization vs unit tests; refactor a long conditional without changing behavior.
