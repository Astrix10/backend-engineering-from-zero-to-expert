# Object Lifecycle and Runtime Collaboration

## Construction
Construction establishes initial valid state. Constructors should reject invalid required data and avoid surprising network or database operations.

## Method invocation
A caller invokes a public operation. The object checks preconditions, performs the behavior it owns, collaborates with dependencies when needed, and preserves invariants before returning.

## References and aliasing
Two variables may refer to the same mutable object. A mutation through one reference is visible through the other. Defensive copies, immutable value objects, and clear ownership rules reduce accidental mutation.

## Identity versus equality
Identity asks whether two references point to the same object. Equality asks whether two objects represent equivalent values. Value objects commonly define equality by their components; entities usually have stable identity while attributes change.

## Lifecycle sketch
    [*] --> Constructing
    Constructing --> Valid: invariants satisfied
    Constructing --> Rejected: invalid input
    Valid --> Collaborating: operation invoked
    Collaborating --> Valid: operation completes
    Rejected --> [*]

If callers can put an object into an invalid state, reconsider field visibility, public operations, and whether a domain-specific type can make invalid values unrepresentable.
