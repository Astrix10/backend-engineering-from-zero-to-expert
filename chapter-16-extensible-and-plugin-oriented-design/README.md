# Chapter 16 — Extensible and Plugin-Oriented Design

## Outcomes
Design extension points that allow new providers, policies, formats, and workflows without modifying stable core logic or creating uncontrolled plugin complexity.

## Extension-point principles
- Start from a demonstrated variation point, not speculative future-proofing.
- Define a narrow, stable port around the capability the core needs.
- Keep provider-specific types and errors inside adapters.
- Select implementations through explicit configuration or a registry.
- Validate configuration at startup and fail fast for missing/ambiguous providers.
- Define lifecycle, thread-safety, timeout, and failure contracts.
- Version extension contracts and test compatibility.

## Common approaches
- Strategy for interchangeable policies.
- Factory/registry for selecting implementations.
- Adapter for external provider APIs.
- Decorator for cross-cutting behavior such as metrics or retry.
- ServiceLoader or dependency-injection discovery for runtime extensions.
- Configuration-driven routing for tenant/region/provider choice.

## Plugin contract checklist
Specify identity, supported capabilities, configuration schema, lifecycle hooks, concurrency model, error taxonomy, timeout expectations, observability, version compatibility, and security boundary. Avoid exposing internal domain objects unless the contract explicitly owns them.

## Lab
Build a notification provider SPI with Email and SMS adapters. Add provider capability metadata, configuration validation, routing policy, metrics decorator, and contract tests. Simulate a provider upgrade and verify the core remains unchanged.

## Acceptance criteria
- Core depends on a domain-owned interface.
- Provider-specific details are isolated.
- Selection is deterministic and observable.
- Configuration errors fail fast.
- Extension lifecycle and compatibility are documented.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [plugin-registry Maven project](labs/plugin-registry/README.md) — Java 21+ source and JUnit 5 tests.
