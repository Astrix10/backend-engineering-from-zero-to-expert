# Chapter 01 — Object-Oriented Programming: Deep Theory

This chapter treats OOP as a way to model behavior and protect business invariants—not as a checklist of syntax features. In product-company LLD interviews, interviewers look for clear responsibilities, correct object boundaries, extensibility without needless abstraction, and the ability to explain trade-offs.

## 1. The object model: identity, state, behavior

An object is a runtime entity with identity, state, and behavior. Identity distinguishes this particular entity over time; state describes its current condition; behavior defines the operations through which it changes or collaborates.

A Customer and a Money value may both be Java objects, but they have different semantics. A customer usually has identity independent of their current name or address. Two Money values with the same amount and currency are usually interchangeable.

### Entity versus value semantics

Use entity semantics when continuity matters: an order remains the same order as its status changes. Use value semantics when only the represented value matters: two equal currency amounts are equivalent.

Value objects should normally be immutable and define equality using all meaningful components. Entities have stable identity and should not accidentally define equality using mutable attributes.

**Interview trap:** not every class needs an ID. An ID is useful when the domain requires identity, not as a universal object-design rule.

## 2. Encapsulation and invariant protection

Encapsulation is not merely making fields private and generating getters/setters. It is designing an API that makes invalid state difficult or impossible to create.

Consider a bank account. Its invariant is balance >= 0. A public setter breaks the invariant because any caller can bypass withdrawal rules. A behavior-oriented API exposes deposit and withdraw, validates inputs, and owns the state transition.

### Example: invariant-preserving account

~~~java
import java.math.BigDecimal;
import java.util.Objects;

/** A simple account that protects its non-negative balance invariant. */
public final class BankAccount {
    private final String accountId;
    private BigDecimal balance;

    /**
     * Creates an account with a valid opening balance.
     *
     * @param accountId stable, non-blank account identifier
     * @param openingBalance non-negative opening balance
     */
    public BankAccount(String accountId, BigDecimal openingBalance) {
        if (accountId == null || accountId.isBlank()) {
            throw new IllegalArgumentException("accountId must not be blank");
        }
        this.accountId = accountId;
        this.balance = requireNonNegative(openingBalance, "openingBalance");
    }

    /** Adds a strictly positive amount to the account. */
    public void deposit(BigDecimal amount) {
        balance = balance.add(requirePositive(amount));
    }

    /** Withdraws an amount only when sufficient funds are available. */
    public void withdraw(BigDecimal amount) {
        BigDecimal validAmount = requirePositive(amount);
        if (balance.compareTo(validAmount) < 0) {
            throw new IllegalStateException("Insufficient funds");
        }
        balance = balance.subtract(validAmount);
    }

    public String getAccountId() { return accountId; }
    public BigDecimal getBalance() { return balance; }

    private static BigDecimal requirePositive(BigDecimal amount) {
        Objects.requireNonNull(amount, "amount");
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        return amount;
    }

    private static BigDecimal requireNonNegative(BigDecimal amount, String name) {
        Objects.requireNonNull(amount, name);
        if (amount.signum() < 0) {
            throw new IllegalArgumentException(name + " must not be negative");
        }
        return amount;
    }
}
~~~

This is an in-memory teaching example, not a production ledger. A real financial system needs currency, scale and rounding rules, auditability, authorization, transaction semantics, idempotency, and durable records.

### Tell, don't ask

Instead of asking an object for internal data and deciding how to mutate it elsewhere, send it a command that expresses intent. account.withdraw(amount) is generally safer than reading the balance, calculating a new value in a service, and calling a setter.

This is a heuristic, not a ban on getters. Queries are appropriate when callers genuinely need information. The key is not to leak mutation authority or duplicate domain rules.

## 3. Abstraction and information hiding

Abstraction identifies the essential contract a client needs. Information hiding conceals design decisions likely to change.

For example, a PaymentAuthorizer contract may expose authorize(PaymentRequest). Whether the implementation calls an acquirer SDK, a simulator, or an internal service is hidden behind the contract.

An interface is justified when it represents a stable domain capability, isolates an external or volatile implementation, enables meaningful substitution, separates policy from mechanism, or provides a useful test seam.

Do not introduce interfaces mechanically. An interface with one implementation is not automatically bad; an interface with no meaningful boundary is not automatically good.

## 4. Inheritance and behavioral substitutability

Inheritance is a subtype relationship, not a code-reuse shortcut. If S extends T, code that expects T must continue to behave correctly when given S.

A classic failure is Square extending Rectangle when Rectangle exposes independent width and height setters. A square cannot preserve the parent's independent-dimension contract without surprising behavior. The problem is behavioral, not syntactic.

Before using inheritance, ask:
1. Is the subtype genuinely a kind of the base type in the domain?
2. Can it honor every public precondition and postcondition?
3. Does it preserve invariants expected by base-type clients?
4. Is the hierarchy stable, or is it used only to share code?

Prefer composition when behavior is optional, replaceable, or varies independently.

## 5. Polymorphism and dynamic dispatch

Polymorphism lets a caller invoke a contract while the runtime object supplies the implementation. It can replace conditional logic when the condition represents a stable family of behaviors.

Example: PricingPolicy can have RegularPricing, SeasonalPricing, and MemberPricing implementations. CheckoutService delegates calculation to the policy rather than knowing every pricing formula.

But not every if statement should become a class. A two-branch condition that is unlikely to vary may be clearer as a conditional. Introduce polymorphism when it improves cohesion, isolates change, or makes the domain model clearer.

## 6. Composition, delegation, and dependency direction

Composition assembles behavior from collaborators. A checkout service can contain a pricing policy, tax calculator, inventory reservation port, and payment authorizer. Each collaborator owns a distinct decision or capability.

Benefits include replaceable behavior without subclass explosion, explicit dependencies, smaller test boundaries, and separation of policy from mechanism. Costs include more types and wiring, unnecessary indirection, and the risk of pushing all behavior into a giant service.

## 7. Cohesion and coupling

Cohesion asks whether responsibilities inside a module belong together. Coupling asks how strongly one module depends on the details of another.

High cohesion does not mean one method per class. A Money type can have arithmetic, comparison, and currency validation because these operations belong to the same concept.

Low coupling does not mean no dependencies. Useful software is made of collaborators. The goal is to make dependencies explicit, narrow, stable, and directed toward contracts where substitution is valuable.

## 8. Immutability, defensive copying, and aliasing

Aliasing occurs when multiple references point to the same mutable object. If a class stores a caller-owned list and later returns it, external code can mutate internal state without using the class API.

Protect ownership by copying mutable constructor inputs, returning immutable snapshots or read-only views, using immutable value types, and documenting ownership when copying is too expensive.

A final reference prevents reassignment of the reference; it does not make the referenced object immutable.

## 9. Equality, hashing, and collection behavior

If two value objects are equal, their hashCode values must be equal. Objects used as keys in hash-based collections should not mutate fields participating in equality while stored in the collection.

For entities, equality by database ID can be appropriate, but be careful with transient objects that do not yet have an ID. Define the lifecycle and equality contract deliberately.

## 10. OOP design in backend services

A useful service design often separates domain objects that enforce business rules, application services that orchestrate a use case, ports that define persistence or external-system boundaries, and adapters that implement those boundaries using frameworks or infrastructure.

Do not confuse this separation with a mandatory number of layers. A small component may need fewer types. Add boundaries when they protect a real rule or change seam.

## 11. Common design smells

- God object: one class owns unrelated workflows and decisions.
- Anemic domain model: objects are only data bags while all rules live in procedural services. This can be acceptable for simple CRUD but harmful for rich domains.
- Feature envy: a method repeatedly reads another object's data to perform that object's responsibility.
- Primitive obsession: domain concepts and validation are scattered across raw strings and numbers.
- Shotgun surgery: one business change requires edits across many unrelated classes.
- Speculative generality: abstractions are added for hypothetical future needs.
- Inheritance for reuse: subtype semantics are sacrificed for shared code.

## 12. Decision framework for interviews

When choosing a design, state which invariant must remain true, which object has the information to enforce it, which behavior is expected to vary, which dependency is external or volatile, what is the simplest design supporting the requirements, and what would trigger a future refactor.

A strong answer explains why a design is sufficient, not merely which OOP term it demonstrates.
