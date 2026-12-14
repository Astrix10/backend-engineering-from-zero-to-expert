# Chapter — Creational Design Patterns: Answers and Explanations

These model answers emphasize reasoning over pattern-name memorization. Adapt the examples to the domain in the interview and explain when the technique is not justified.

## 1. What problem do creational patterns solve, and when is direct construction better?

Creational patterns isolate complex, variable, or invariant-sensitive object construction. If a class has a simple constructor and no meaningful variation, direct construction is clearer. A pattern is justified when it centralizes validation, hides implementation selection, or builds a valid object from many optional inputs.

## 2. Explain Factory Method and distinguish it from a Simple Factory.

Factory Method lets subclasses or implementations decide which product to create through an overridable creation method. A Simple Factory is a helper that selects and constructs a concrete type, often using configuration or a discriminator; it is useful but is not the GoF Factory Method pattern. Choose based on whether creation variation belongs to polymorphic subclasses or a centralized selection policy.

## 3. When is Abstract Factory appropriate?

Use it when clients must create families of related objects that must be compatible, such as a provider-specific payment client, token signer, and webhook verifier. The factory guarantees that the set belongs to one provider or environment. It is excessive when there is only one independent object or the products do not form a coherent family.

## 4. Explain Builder and the invariants it can protect.

Builder assembles an object step by step and validates the complete configuration before construction. It is useful for objects with many optional parameters or readable test setup. Required fields should still be enforced, and build() should reject invalid combinations. Do not use a builder for every two-field immutable value object.

## 5. When is Singleton harmful in backend applications?

A globally accessible mutable singleton hides dependencies, complicates tests, and can introduce shared-state races. In Spring, singleton scope means one bean instance per container, not the GoF guarantee of one instance in the entire process. Stateless services are often safe as singleton beans; mutable request-specific state is not.

## 6. How does Prototype differ from constructing a fresh object?

Prototype creates a new object by copying an existing configured instance. It is useful when setup is expensive or variants are derived from a template. Copy semantics must define deep versus shallow copying, especially for mutable nested objects. If construction is cheap, a normal constructor or factory is safer and simpler.

## 7. How would you choose between constructor injection, factory, and builder?

Use constructor injection to supply a class's required collaborators. Use a factory when selecting or encapsulating which implementation to instantiate. Use a builder when assembling one complex value with optional parameters and validation. These solve different problems and can be combined without conflating dependency wiring with domain object construction.

## 8. How do you prevent partially initialized objects?

Make required dependencies constructor parameters, validate arguments before assigning state, and avoid public no-argument constructors for domain objects that require invariants. Use factories/builders to gather complex inputs before creating the object. Framework serialization or ORM requirements may need special constructors, but keep invalid intermediate states out of the domain API.

## 9. How would you test a factory that selects implementations from configuration?

Test each supported configuration, unknown values, missing values, and incompatible combinations. Assert the selected implementation and its behavior, not private branching details. If the factory creates provider adapters, run contract tests against each adapter and verify configuration validation fails fast at startup.

## 10. Design object creation for a payment request with provider-specific options.

Keep a provider-neutral PaymentCommand with amount, currency, idempotency key, and customer reference. A provider adapter maps that command to its provider SDK request. If providers require distinct optional capabilities, model typed option objects or capability-specific interfaces and validate compatibility in a factory. Avoid a giant DTO with dozens of nullable vendor-specific fields.

## Answer quality checklist
- State the problem the principle or pattern solves.
- Explain the design intent using a concrete backend example.
- Identify trade-offs, failure modes, and testing implications.
- Explain when a simpler design is preferable.
