# Learning Method

## Repeatable LLD workflow
1. **Clarify:** record actors, use cases, constraints, assumptions, and out-of-scope behavior.
2. **Discover:** identify candidate entities, value objects, services, policies, and events. Do not turn every noun into a class.
3. **State invariants:** record rules that must always hold, such as a reservation never having negative capacity.
4. **Assign responsibilities:** place behavior with the object that owns the information needed to enforce it.
5. **Draw:** use class diagrams for structure, sequence diagrams for collaboration, and state diagrams for lifecycle rules.
6. **Implement:** introduce abstractions only when they create a meaningful boundary or variation point.
7. **Test:** cover normal paths, boundaries, invalid input, failures, and state transitions.
8. **Review:** explain what can change easily, what is coupled, and which complexity was intentionally avoided.

## Design review checklist
- Are requirements and assumptions explicit?
- Does each class have a coherent responsibility?
- Are invariants enforced at the correct boundary?
- Are mutable objects protected from unsafe sharing?
- Are dependencies explicit and directed toward stable abstractions where useful?
- Are interfaces small and meaningful?
- Are errors represented consistently?
- Are tests deterministic and focused?
- Is the design simpler than the problem warrants?

## Interview communication
Walk through requirements → assumptions → domain model → responsibilities → APIs → key flows → edge cases → tests → trade-offs. State assumptions instead of silently inventing requirements.
