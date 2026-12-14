# Exercise Solutions — OOP Foundations

Reference answers; alternative designs are acceptable when invariants and trade-offs are clear.

1. The Order class defines data and operations. An order object is one runtime order with identity, state, and behavior.
2. Callers can mutate items without validation. Keep the collection private and expose domain operations plus an immutable snapshot.
3. Encapsulation controls access to state and protects invariants. Abstraction exposes a useful contract while hiding implementation details.
4. Money can contain amount and currency. Reject null currency and invalid scale if the domain requires fixed scale; disallow mixed-currency arithmetic unless conversion is explicit. Make it immutable with value equality.
5. Penguin cannot honor the parent's promise that every Bird can fly. Separate shared bird behavior from a Flyable capability.
6. Define a TaxPolicy contract and inject an implementation into a calculator. The calculator coordinates; policies own formulas.
7. Entity identity (e.g. order ID) persists while attributes change. Value equality compares meaningful components (e.g. amount and currency).
8. The service is coupled to construction and a concrete implementation. Inject a narrow interface and compose the concrete implementation at the application boundary.
9. Keep status private; expose transition methods that validate the current state. Reject repeated confirmation and test every allowed and disallowed transition.
10. Return an immutable snapshot, or expose read-only query methods without a collection accessor. Snapshot is convenient; query methods may avoid copying large collections.
11–12. Satisfy every acceptance criterion; test normal, boundary, and invalid inputs.
