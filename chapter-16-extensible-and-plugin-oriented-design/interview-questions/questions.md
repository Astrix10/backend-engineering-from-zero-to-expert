# Chapter 16 — Interview Questions: Extensible and Plugin-Oriented Design

## Beginner
1. What is an extension point?
2. How does Strategy support extensibility?
3. Why should core code depend on an interface it owns?
4. What is the role of an adapter?
5. Why can too many abstractions be harmful?

## Intermediate
6. Design a provider registry for email and SMS.
7. Compare compile-time wiring with runtime plugin discovery.
8. How should plugin configuration be validated?
9. How do you isolate provider-specific exceptions?
10. How can decorators add metrics without changing providers?

## Advanced
11. How do you version a plugin contract?
12. How do you handle plugins with different capabilities?
13. What lifecycle and thread-safety guarantees should a plugin API define?
14. How do you prevent one plugin from destabilizing the host component?
15. How do you test third-party adapters consistently?

## Expert / Staff
16. Design a multi-tenant payment provider extension framework.
17. How do you roll out a new provider while preserving deterministic routing?
18. How should a plugin system handle configuration secrets and untrusted extensions?
19. When is a modular monolith preferable to a dynamic plugin architecture?
20. How do you retire an extension contract safely?

## Scenarios
21. A new tax provider requires fields not supported by the current interface. Evolve the contract without leaking provider types.
22. Two plugins claim the same capability and priority. Define deterministic resolution.
23. A plugin blocks indefinitely during shutdown. Design lifecycle controls.
