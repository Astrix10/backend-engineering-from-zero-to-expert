# Chapter 01 — Assessment

## Section A — Concepts

1. Explain encapsulation using an invariant, not merely private fields.
2. Distinguish entity identity from value equality.
3. Explain why final references do not guarantee deep immutability.
4. Describe one valid use of inheritance and one case where composition is safer.
5. Explain how cohesion and coupling affect change cost.

## Section B — Code review

Review this pseudocode:

~~~java
class Wallet {
    public BigDecimal balance;
}
class Checkout {
    void pay(Wallet wallet, BigDecimal amount) {
        wallet.balance = wallet.balance.subtract(amount);
    }
}
~~~

Identify at least four design defects and propose a corrected API. Include null, sign, and insufficient-funds behavior.

## Section C — Design scenario

Design a promotion engine with fixed-amount and percentage promotions. Requirements:
- promotions cannot produce a negative final price;
- only one promotion may be applied in the first version;
- new promotion types may be added;
- invalid configurations are rejected;
- calculations are deterministic and testable.

Deliver a class diagram, public API, implementation, unit tests, and a note explaining whether Strategy is justified.

## Section D — Expert discussion

A legacy backend has 40 services depending on a mutable Customer object. A proposed change makes it immutable and replaces setters with constructors. Describe a safe migration plan, compatibility strategy, testing approach, and rollout risks.

## Scoring rubric (100 points)

- Correct concepts and vocabulary: 15
- Invariant and lifecycle modeling: 20
- Responsibility assignment and cohesion: 20
- Appropriate abstraction and trade-offs: 15
- Code correctness and edge cases: 15
- Test quality: 10
- Clarity of explanation: 5

A high score requires explaining why the design is appropriate, not just naming patterns.
