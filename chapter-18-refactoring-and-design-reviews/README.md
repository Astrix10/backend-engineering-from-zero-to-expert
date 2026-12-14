# Chapter 18 — Refactoring and Design Reviews

## Outcomes
Improve an existing design safely, identify code smells as symptoms rather than automatic rules, preserve behavior through tests, and conduct reviews focused on risk, clarity, and maintainability.

## Refactoring discipline
1. Establish current behavior with characterization tests.
2. Identify the design pressure: duplication, coupling, low cohesion, unclear ownership, or change frequency.
3. Make small behavior-preserving transformations.
4. Run focused and full tests after each meaningful step.
5. Separate structural refactoring from feature changes where possible.
6. Measure outcomes and remove obsolete abstractions.

## Common smells and candidate moves
- Long method → extract cohesive method.
- Feature envy → move behavior to the data/behavior owner.
- Shotgun surgery → consolidate rule ownership.
- Divergent change → split responsibilities.
- Primitive obsession → introduce value object when it carries validation/meaning.
- God object → identify cohesive capabilities and boundaries.
- Boolean parameter explosion → use intention-revealing operations or parameter object.
- Speculative generality → simplify unused extension points.

## Design review rubric
- Requirements and invariants are explicit.
- Responsibilities and dependencies are clear.
- Error, concurrency, and transaction behavior are defined.
- Security and data exposure are considered.
- Tests cover meaningful behavior and failure cases.
- Performance claims are evidence-based.
- Migration, observability, and operability are addressed.
- Complexity is proportional to the problem.

## Lab
Take a deliberately tangled order service. Add characterization tests, identify change hotspots, refactor in small steps, and submit a design review describing trade-offs and residual risks.

## Acceptance criteria
- Refactoring preserves externally observable behavior.
- Each change has a focused rationale.
- Tests fail before the fix when appropriate.
- Review feedback is actionable and respectful.
- Design decisions include alternatives and consequences.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [safe-refactoring-example Maven project](labs/safe-refactoring-example/README.md) — Java 21+ source and JUnit 5 tests.
