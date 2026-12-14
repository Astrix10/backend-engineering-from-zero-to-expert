# Chapter — Behavioral Design Patterns: Answers and Explanations

These model answers emphasize reasoning over pattern-name memorization. Adapt the examples to the domain in the interview and explain when the technique is not justified.

## 1. Explain Strategy and how it differs from State.

Strategy encapsulates interchangeable algorithms selected by context, such as tax calculation or shipping cost. State encapsulates behavior that changes because an object moves through a lifecycle, such as an order being pending, paid, or shipped. Strategy is usually selected by policy/configuration; State transitions are governed by events and legal lifecycle rules. Both use delegation, but their domain intent differs.

## 2. When is Observer appropriate, and what delivery guarantees does it not provide?

Observer notifies interested subscribers when a subject changes, reducing direct coupling between publisher and consumers. In-process observers are useful for local reactions but do not automatically provide durable delivery, retries, ordering across processes, or exactly-once effects. For critical cross-process events, persist the event reliably and define idempotent consumer behavior rather than relying on an in-memory callback.

## 3. Explain Command and its use in audit or retryable workflows.

Command represents an action as data: operation type, target, parameters, actor, and correlation/idempotency identity. It can be queued, audited, validated, or retried. A command object alone does not make execution safe; retries require idempotency, stable semantics, and clear handling of partial completion. Avoid serializing arbitrary executable objects as commands.

## 4. When would you use Template Method instead of Strategy?

Template Method defines a fixed algorithm skeleton in a base class with selected overridable steps. Strategy composes an interchangeable algorithm object. Template Method fits stable workflows with controlled variation; Strategy fits runtime selection and independent implementations. Inheritance makes Template Method less flexible and creates subclass compatibility obligations.

## 5. Explain Chain of Responsibility with validation or authorization.

A request passes through ordered handlers, each of which may validate, enrich, reject, or delegate. A validation chain can stop at the first failure or collect multiple violations. Define ordering, short-circuit semantics, and whether handlers are pure. Avoid a chain when a simple sequential method is clearer or when hidden handler ordering makes behavior hard to debug.

## 6. What problem does Mediator solve, and when does it become a god object?

Mediator centralizes communication among collaborating components so they do not all reference each other. It becomes a god object when it owns every business decision, workflow, and state transition. Keep it focused on coordination and move domain rules to the relevant objects or policies. If participants are simple, direct collaboration may be clearer.

## 7. How does Iterator encapsulate traversal?

Iterator exposes sequential access without revealing a collection's internal representation. It allows clients to traverse a structure consistently and can support lazy access. In Java, Iterable and Iterator provide standard contracts. Be careful with concurrent modification and whether traversal is a snapshot or a live view.

## 8. Explain Visitor and the trade-off when adding new element types.

Visitor separates operations from a stable object structure, making it easy to add new operations without changing each element class. It makes adding new element types harder because every visitor may need a new visit method. Use it when the element hierarchy is stable and many operations vary; avoid it for frequently changing domain types.

## 9. Design a stateful order lifecycle without a large switch statement.

Define explicit states and legal transitions such as PENDING→PAID→FULFILLED or PENDING→CANCELLED. Encapsulate transition checks in the aggregate or state objects, and expose commands such as markPaid and cancel. Persist the current state and validate transitions transactionally. Use a State pattern only if state-specific behavior is sufficiently complex; a transition table may be simpler.

## 10. How do you prevent behavioral patterns from becoming unnecessary indirection?

Start with the change or collaboration problem, then choose the smallest pattern that makes it explicit. Count the new types, navigation cost, and testing burden against the flexibility gained. Prefer straightforward conditionals for small stable behavior. Refactor toward a pattern when variation, lifecycle, or collaboration complexity actually emerges.

## Answer quality checklist
- State the problem the principle or pattern solves.
- Explain the design intent using a concrete backend example.
- Identify trade-offs, failure modes, and testing implications.
- Explain when a simpler design is preferable.
