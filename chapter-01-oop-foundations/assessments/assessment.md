# Chapter 01 Assessment

## Knowledge check
1. Which concept ensures an object controls how internal state changes? A) Inheritance B) Encapsulation C) Overloading D) Serialization
2. Which is usually best modeled with composition? A) A payment processor has a retry policy B) A square is a geometric shape C) A savings account is a bank account D) A dog is an animal
3. Main risk of returning a mutable internal collection? A) Slower compilation B) External code can violate invariants C) More startup allocation D) Prevents polymorphism
4. Explain identity versus equality in two or three sentences.
5. Design a pluggable notification sender contract. What belongs in the contract and what remains implementation-specific?

## Practical assessment
Implement a Reservation with ID, positive seat count, and states REQUESTED, CONFIRMED, CANCELLED. Only REQUESTED may transition to CONFIRMED or CANCELLED; terminal states cannot transition again. Test valid and invalid transitions.

## Answer key
1. B. 2. A. 3. B. 4. Identity distinguishes a particular object; equality determines whether two objects represent equivalent values. 5. A contract could expose send(Notification) and a documented result/error model. Provider credentials, HTTP clients, retries, and provider payloads belong in implementations.
