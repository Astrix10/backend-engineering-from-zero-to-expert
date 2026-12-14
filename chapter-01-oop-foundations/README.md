# Chapter 01 — Object-Oriented Programming Foundations

LLD is about assigning state and behavior to collaborating objects. Pattern names are not a substitute for understanding object boundaries.

## Objectives
- Explain class, object, identity, state, and behavior.
- Apply encapsulation and information hiding.
- Distinguish abstraction from implementation.
- Use inheritance and polymorphism safely.
- Prefer composition when behavior varies independently.
- Keep invariants inside the object that owns them.
- Model immutable value objects and mutable entities deliberately.
- Explain object ownership, aliasing, equality and lifecycle.

## Contents
- [Core theory](theory/theory.md)
- [Object lifecycle](theory/object-lifecycle.md)
- [Class model](diagrams/class-model.md)
- [Bank account UML class diagram](diagrams/bank-account-class-model.md)
- [Sequence diagrams](diagrams/sequence-diagrams.md)
- [Worked Java examples](examples/README.md)
- [Runnable bank account lab](labs/lab-01-bank-account/README.md)
- [Exercises](exercises/README.md) and [reference solutions](exercises/solutions.md)
- [Interview questions](interview-questions/questions.md)
- [Detailed interview answers](interview-questions/answers-and-explanations.md)
- [Assessment](assessments/assessment.md)

## Hands-on completion path
1. Read the theory and object lifecycle notes.
2. Trace the class and sequence diagrams.
3. Run the worked examples and identify the invariant each object protects.
4. Execute the Maven lab with `mvn clean test`.
5. Complete the exercises before reading the solutions.
6. Attempt the assessment under interview conditions.

## Exit criterion
Design a small domain model without public mutable fields; explain object responsibilities, identity/equality and trade-offs; implement the bank-account lab; and demonstrate through tests that invalid operations cannot corrupt its invariant.
