# Chapter 03 — UML and Behavioral Modeling: Deep Theory

UML is a communication and reasoning tool, not an end in itself. In an LLD interview, draw only the views that clarify responsibilities, collaborations, state transitions, and important constraints. A diagram that is not connected to requirements adds decoration rather than confidence.

## 1. Choose the diagram for the question

- Class diagram: what types exist, what they own, and how they relate.
- Sequence diagram: which participants send which messages, and in what order.
- State machine: which states are valid and which transitions are permitted.
- Activity diagram: how a workflow branches, loops, or runs in parallel.
- Component diagram: which deployable or logical components depend on one another. Use carefully; system decomposition may be HLD.

Do not draw every diagram for every problem. Select the smallest set that answers the design question.

## 2. Class diagrams

A class diagram communicates static structure: class/interface names, selected attributes, important operations, and relationships.

Show:
- domain-relevant types;
- ownership of important state;
- public operations that express behavior;
- dependencies that matter to change or testability;
- multiplicity where cardinality affects correctness.

Avoid listing every getter, setter, private helper, or framework annotation. Too much detail makes the model harder to review.

### Relationships

- Association: a structural relationship between instances.
- Dependency: one element temporarily uses another.
- Generalization: inheritance/subtyping.
- Composition: strong whole-part ownership; lifecycle and ownership are controlled by the whole.
- Aggregation: weak whole-part relationship. Its semantics are often interpreted inconsistently, so use it only when it adds clarity.

Multiplicity matters. For example, one Book may have many BookCopies, while each BookCopy belongs to one Book in a simple catalog model.

## 3. Sequence diagrams

A sequence diagram shows participants and messages over time for one scenario. It is useful for discovering missing collaborators, misplaced responsibilities, hidden synchronous calls, and failure handling.

Include:
- actor or caller;
- boundary/API participant when relevant;
- application service;
- domain object or policy;
- repository or external port;
- return values only when they clarify the flow;
- alternate paths for important failures.

Use message names that describe intent, such as reserveInventory or authorizePayment, rather than generic doWork.

### Important distinction

A sequence diagram is not proof of concurrency correctness. If two requests can execute simultaneously, show or document the synchronization/transaction boundary and the invariant being protected. A happy-path sequence alone can hide race conditions.

## 4. State machine diagrams

Use a state machine when behavior depends on lifecycle state and only certain transitions are valid.

For each transition, define:
- source state;
- triggering operation/event;
- guard condition;
- side effect;
- destination state;
- failure behavior.

Example order lifecycle: DRAFT → SUBMITTED → PAID → FULFILLED, with cancellation allowed only in defined states. Avoid vague status strings and undocumented transitions.

A state diagram should make illegal transitions visible. Terminal states should be explicit.

## 5. Activity diagrams

Activity diagrams are useful when a use case has decisions, loops, parallel actions, or compensating paths. For example, checkout may validate a cart, reserve stock, authorize payment, then confirm the order; a failed authorization may release the reservation.

Do not use an activity diagram as a substitute for a class model. It answers a different question.

## 6. Diagram consistency

Keep diagrams consistent with requirements and code:
- every message should correspond to a plausible operation;
- every state transition should have a rule and test;
- multiplicities should reflect actual domain constraints;
- composition should not be used merely to mean “has a field”;
- interfaces should represent meaningful boundaries;
- diagrams should be updated when responsibilities change.

## 7. From use case to design

A practical workflow:
1. Select one important use case.
2. Write its success and failure paths.
3. Identify the participants needed to fulfill it.
4. Assign each message to the object that owns the decision.
5. Draw the sequence.
6. Extract stable types and relationships into a class diagram.
7. Model lifecycle constraints separately if needed.
8. Check the design against invariants and edge cases.

## 8. Common UML mistakes

- Drawing classes before understanding requirements.
- Turning every database table into a domain class.
- Showing every field and accessor.
- Treating composition as a synonym for any reference.
- Omitting failure paths from sequence diagrams.
- Modeling status as a field without showing legal transitions.
- Drawing a sequence where one service performs every operation.
- Treating diagrams as implementation proof rather than design communication.

## 9. Interview expectations

At junior levels, diagrams should be readable and correct. At senior levels, they should reveal ownership, invariants, extension points, and failure paths. At Staff level, explain which details belong in LLD versus HLD, how diagrams guide team alignment, and how the model evolves safely.
