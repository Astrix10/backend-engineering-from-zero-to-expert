# OOP Foundations — Core Theory

## 1. Class and object
A **class** defines a type: the data an instance can hold and the operations it supports. An **object** is a runtime instance with identity, state, and behavior. Identity distinguishes one object from another; state is its current data; behavior is the operations through which it collaborates.

## 2. Encapsulation
Encapsulation combines state with the operations that protect it. Callers should not be able to put an object into an invalid state by directly editing its fields.

Poor design: a BankAccount with a public mutable balance allows any caller to assign a negative amount.

Better design: keep balance private, validate opening balance, and expose deposit/withdraw operations that enforce positive amounts and sufficient funds. Use BigDecimal for monetary values rather than binary floating-point types.

    public final class BankAccount {
        private BigDecimal balance;
        public BankAccount(BigDecimal openingBalance) {
            Objects.requireNonNull(openingBalance);
            if (openingBalance.signum() < 0) throw new IllegalArgumentException("Negative opening balance");
            this.balance = openingBalance;
        }
        public void deposit(BigDecimal amount) {
            requirePositive(amount);
            balance = balance.add(amount);
        }
        public void withdraw(BigDecimal amount) {
            requirePositive(amount);
            if (balance.compareTo(amount) < 0) throw new IllegalStateException("Insufficient funds");
            balance = balance.subtract(amount);
        }
        public BigDecimal getBalance() { return balance; }
        private static void requirePositive(BigDecimal amount) {
            Objects.requireNonNull(amount);
            if (amount.signum() <= 0) throw new IllegalArgumentException("Amount must be positive");
        }
    }

The snippet assumes imports for BigDecimal and Objects. In a production domain, define currency and rounding rules explicitly.

## 3. Abstraction
Abstraction exposes a useful contract while hiding implementation details. For example, a PaymentGateway contract can expose charge(PaymentRequest) while provider-specific HTTP details remain inside implementations. Do not create an interface for every class; use one when it represents a useful boundary, variation point, or test seam.

## 4. Inheritance
Inheritance models an is-a relationship and allows a subtype to be used where its base type is expected. A subtype must preserve the behavioral contract of its parent. It becomes fragile when subclasses disable expected operations, inherit irrelevant state, or require callers to know the concrete subtype. Favor composition when the relationship is has-a or behavior varies independently.

## 5. Polymorphism
Polymorphism allows code to use a stable contract while runtime implementations vary. A checkout component can depend on a DiscountPolicy rather than branch on every discount type. Add a policy abstraction when the variation is real, not merely to avoid a small conditional.

## 6. Composition
Composition builds behavior by delegating to collaborators. A CheckoutService may coordinate a PaymentGateway, TaxPolicy, and ReceiptSender without owning provider-specific details.

## 7. Cohesion and coupling
High cohesion means a type's data and methods serve one focused purpose. Low coupling means a type knows as little as practical about collaborators' internals. These are design goals, not mechanical rules about class size.

## 8. Immutability
An immutable object cannot change after construction. Immutability reduces the number of states callers must reason about and is useful for value objects and shared data. A final reference does not make the referenced object immutable; defensive copies may still be required.

## 9. Rules of thumb
1. Keep fields private.
2. Validate required data at construction and behavior boundaries.
3. Keep invariants close to the state they protect.
4. Prefer explicit dependencies over hidden global state.
5. Prefer composition for interchangeable behavior.
6. Keep public APIs small and intention-revealing.
7. Avoid speculative abstractions; refactor when real variation emerges.
