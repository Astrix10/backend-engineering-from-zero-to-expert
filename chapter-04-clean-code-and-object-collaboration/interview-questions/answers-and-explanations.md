# Chapter — Clean Code and Object Collaboration: Answers and Explanations

These model answers emphasize reasoning over pattern-name memorization. Adapt the examples to the domain in the interview and explain when the technique is not justified.

## 1. How do you distinguish readable code from merely short code?

Readable code makes intent, invariants, and control flow easy to verify. Short code may compress logic into nested ternaries, streams, or clever abstractions that increase cognitive load. In a checkout flow, explicit steps such as validateCart, calculatePrice, reserveStock, and authorizePayment can be clearer than one dense expression. Optimize for the reader's ability to reason about correctness, not character count.

## 2. What does a method's size tell you, and why is a fixed line limit a poor rule?

A long method is a signal to inspect responsibility, branching, state mutation, and abstraction level; it is not proof of a defect. A 70-line algorithm with one cohesive invariant may be clearer than ten tiny methods that obscure the flow. Extract when a block has a meaningful name, independent reason to change, or reusable policy. Avoid arbitrary line-count rules.

## 3. Explain command-query separation with a backend example.

A command changes state; a query returns information without changing observable state. For example, reserveInventory(sku, quantity) is a command, while availableQuantity(sku) is a query. Mixing them creates surprising side effects, complicates retries, and makes caching and testing harder. A command may return its result or identifier, but callers should not mistake it for a harmless read.

## 4. What makes a method's name intention-revealing?

The name communicates the domain action and its important contract. confirmBooking is stronger than updateStatus because it implies a legal transition and validation. Names should not promise more than the method guarantees: sendNotification should not imply delivery if it only queues a request. Pair names with clear parameter types and documented failure behavior.

## 5. How do you decide whether a class has too many responsibilities?

Look for independent reasons to change, unrelated collaborators, mixed levels of abstraction, and tests that need many unrelated fixtures. A class handling pricing, persistence, email, and audit logging likely combines responsibilities. Split along cohesive policies or use cases, not simply by counting methods. Ensure the resulting collaborators have meaningful contracts rather than becoming pass-through wrappers.

## 6. Explain Law of Demeter. What problem does it prevent, and what are its limits?

The principle discourages navigating long object chains such as order.getCustomer().getAddress().getCountry(), which couples callers to internal object structure. Prefer asking a collaborator for a domain-relevant operation or value. It is a heuristic, not a ban on all getters: DTO traversal and query projections may be perfectly appropriate. Do not add forwarding methods everywhere without improving ownership.

## 7. What is temporal coupling? How can an API make required call order explicit?

Temporal coupling exists when operations are only valid in a particular sequence but the API does not express that requirement. For example, capturePayment must follow authorization. Model lifecycle states and expose state-appropriate operations, or return a distinct AuthorizedPayment handle that supports capture. Validate transitions at runtime as well; compile-time types cannot cover every persisted or asynchronous lifecycle.

## 8. How would you refactor a method with nested conditionals and multiple side effects safely?

First add characterization tests around existing outcomes, side effects, and exception behavior. Name domain decisions, extract cohesive policies, and isolate side effects behind ports. Refactor one branch at a time while preserving transaction and ordering semantics. Compare behavior with tests and logs; do not redesign business rules during a mechanical refactor unless separately agreed.

## 9. How do you handle exceptions without hiding failures or leaking implementation details?

Translate exceptions at boundaries where a lower-level detail should become a stable domain or API error, while retaining the cause for diagnostics. Do not catch and ignore exceptions or return success-shaped defaults after failure. Distinguish validation, conflict, not-found, transient dependency, and unexpected failures. Log once at an appropriate boundary with correlation context, avoiding duplicate stack traces and sensitive data.

## 10. How would you review a pull request for maintainability beyond formatting and naming?

Trace the use case and ask whether responsibilities, invariants, error semantics, and ownership are clear. Inspect tests for behavior and edge cases, not just line coverage. Check whether abstractions correspond to real variation, whether dependencies point in the right direction, and whether transaction or concurrency assumptions are explicit. Consider migration and compatibility impact before approving.

## Answer quality checklist
- State the problem the principle or pattern solves.
- Explain the design intent using a concrete backend example.
- Identify trade-offs, failure modes, and testing implications.
- Explain when a simpler design is preferable.
