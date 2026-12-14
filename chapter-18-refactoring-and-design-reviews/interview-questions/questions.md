# Chapter 18 — Interview Questions: Refactoring and Design Reviews

## Beginner
1. What is refactoring?
2. How is refactoring different from rewriting?
3. Name common code smells and explain why they matter.
4. Why should tests precede risky refactoring?
5. What makes a code review useful?

## Intermediate
6. Explain extract method, move method, and replace primitive with value object.
7. How do characterization tests help with legacy systems?
8. How do you refactor duplicated business rules safely?
9. When should you remove an abstraction?
10. How do you review a pull request that mixes refactoring and feature behavior?

## Advanced
11. How do you identify a god object and split it without creating excessive coupling?
12. How do you refactor a public API without breaking consumers?
13. What is strangler-style migration at a component boundary?
14. How do you distinguish a code smell from a deliberate trade-off?
15. How do you handle a disagreement about design in review?

## Expert / Staff
16. Lead a refactoring initiative across a high-risk payment module with limited test coverage.
17. How do you prioritize technical debt across teams?
18. What evidence should justify a major abstraction or framework?
19. How do you preserve delivery velocity while improving design quality?
20. How do you conduct a design review for a component with concurrency and transaction risks?

## Scenarios
21. A 1,500-line service has multiple teams modifying it. Propose an incremental decomposition plan.
22. A refactor passes unit tests but changes behavior under concurrent requests. What was missed?
23. A review thread is stuck between two valid designs. How do you reach a decision?
