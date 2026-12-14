# Requirements and Domain Discovery

## Functional requirements
Functional requirements describe observable behavior. Examples: a member can borrow an available copy; a member cannot exceed the active-loan limit; a returned copy becomes available after return processing. Avoid vague statements such as “manage books.”

## Quality attributes and constraints
Quality attributes describe how well software behaves: latency, availability, security, accessibility, and maintainability. Constraints are imposed boundaries such as language, database, compliance, or deployment environment. In LLD, focus on attributes that change component responsibilities or contracts. System-wide capacity and multi-region topology belong primarily in HLD.

## Actors and use cases
An actor is a role or external system interacting with software. A use case describes a goal-oriented interaction. Capture actor, goal, preconditions, success flow, alternate/failure flows, postconditions, and business rules.

## Domain vocabulary
Use business terms precisely. A Book may describe a title, while a BookCopy represents one physical lendable item. Confusing the two leads to incorrect availability logic.

## Modeling candidates
- Entity: has stable identity and lifecycle.
- Value object: defined by values; usually immutable.
- Policy: encapsulates a business rule or decision that may vary.
- Domain service: domain behavior that does not naturally belong to one entity/value object.
- Application service: coordinates a use case and collaborators.

These are modeling tools, not mandatory class categories.

## Assumptions and edge cases
Write assumptions explicitly. If the prompt does not say whether a member can reserve a book, record an open question rather than silently inventing behavior. Ask about duplicate requests, missing records, invalid transitions, concurrent attempts, partial failures, retries, expired resources, and repeated submissions.
