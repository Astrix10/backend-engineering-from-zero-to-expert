# UML and Behavioral Modeling

## Class diagrams
A class diagram describes static structure: types, attributes, operations, and relationships. Use it to communicate responsibilities and dependencies, not every getter and field.

- Association: one type knows or collaborates with another.
- Dependency: one element temporarily uses another.
- Generalization: inheritance/subtype relationship.
- Composition: strong whole-part ownership where the part lifecycle is controlled by the whole.
- Aggregation: weaker whole-part relationship; use sparingly because teams interpret it inconsistently.

## Sequence diagrams
A sequence diagram shows time-ordered messages between participants for one scenario. It exposes orchestration, missing responsibilities, and unexpected coupling.

## State diagrams
A state diagram models valid states and transitions. Every transition should have a trigger, guard where relevant, and effect.

## Diagram discipline
Start from a use case, name messages after domain operations, show only relevant participants, label important alternate flows, and treat diagrams as explanatory artifacts. Code remains the executable source of truth.
