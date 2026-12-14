# Chapter — Structural Design Patterns: Answers and Explanations

These model answers emphasize reasoning over pattern-name memorization. Adapt the examples to the domain in the interview and explain when the technique is not justified.

## 1. Explain Adapter and where it belongs in a layered backend.

Adapter translates one interface or data model into another. A Stripe-like provider adapter can implement a domain-owned PaymentGateway while mapping domain commands to vendor SDK calls and translating provider responses. Keep it at the infrastructure boundary so vendor types do not infect domain logic. Test both mapping and error translation.

## 2. How does Decorator differ from inheritance?

Decorator wraps an object behind the same contract and adds behavior by delegation, allowing behavior to be composed at runtime. Inheritance changes behavior through a subtype relationship and is fixed by the class hierarchy. Decorators are useful for metrics, caching, tracing, or policy layers, but wrapper order can affect semantics.

## 3. When would you use Facade?

A Facade offers a simpler entry point over a subsystem with several collaborators. A CheckoutFacade might coordinate cart validation, pricing, and order placement for a caller that should not know those details. In layered systems, an application service often already plays this role. Avoid adding a facade that only renames a single method.

## 4. Explain Composite with a domain or UI-independent backend example.

Composite lets clients treat individual objects and groups uniformly through a shared contract. A pricing rule tree can contain a leaf rule or an AND/OR group of rules. The design simplifies recursive evaluation, but must define short-circuiting, ordering, and error behavior. Do not force a tree when the domain is naturally flat.

## 5. How does Proxy differ from Decorator?

Both wrap an object, but a Proxy primarily controls access, such as lazy loading, authorization, or remote invocation. A Decorator primarily adds responsibilities while preserving the interface. The distinction is intent; implementation may look similar. Spring AOP proxies intercept calls for transactions or security, so self-invocation and proxy boundaries matter.

## 6. When is Bridge useful?

Bridge separates an abstraction from its implementation so both can vary independently. For example, a report-generation abstraction can use different rendering engines without creating a subclass for every report-engine combination. It is useful when two independent dimensions of variation would otherwise create combinatorial inheritance. It adds indirection and should be driven by actual independent variation.

## 7. Explain Flyweight and the trade-off between memory and shared state.

Flyweight shares immutable intrinsic state across many logical objects while keeping per-instance extrinsic state outside. A parser may share token metadata or a rendering engine may share immutable glyph definitions. Shared objects must not hold request-specific mutable data. The benefit is lower memory use; the costs are lookup complexity and stricter state separation.

## 8. How do you prevent an adapter from leaking vendor types into the domain?

Define domain-owned request, response, and error types, then map at the adapter boundary. Do not return SDK response objects or throw vendor-specific exceptions through the port. Preserve useful provider codes as normalized metadata where needed. This isolates upgrades and makes domain tests independent of the vendor library.

## 9. Design a decorator chain for logging, metrics, and retry around a gateway.

Wrap the raw gateway with metrics and tracing decorators, and apply retry only when the operation and error are safe to retry. For payment commands, retries require idempotency keys and classification of ambiguous outcomes. Make ordering explicit: logging should capture attempts and final outcome; metrics should distinguish attempt count from logical operation count. Test timeout and duplicate behavior.

## 10. How would you choose between Facade, Adapter, and a simple wrapper?

Use Adapter when translating an incompatible contract, Facade when simplifying collaboration across a subsystem, and a simple wrapper when adding a small focused boundary without a recognized pattern's complexity. Choose by intent and ownership, not pattern vocabulary. If the wrapper does not isolate change or simplify use, remove it.

## Answer quality checklist
- State the problem the principle or pattern solves.
- Explain the design intent using a concrete backend example.
- Identify trade-offs, failure modes, and testing implications.
- Explain when a simpler design is preferable.
