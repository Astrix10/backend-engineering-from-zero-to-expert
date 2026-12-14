# Engineering Review — Payment Connector Factory

## Design intent
The factory resolves a provider identifier to a connector implementation. Registry keys must be unique and stable; unknown providers must fail explicitly. Connector construction/configuration should remain separate from payment orchestration.

## Interaction
```mermaid
sequenceDiagram
    participant A as Application
    participant F as PaymentConnectorFactory
    participant R as Registry
    participant P as ProviderConnector
    A->>F: create(providerKey)
    F->>R: resolve(providerKey)
    R-->>F: connector provider
    F->>P: create/configure
    P-->>A: connector
```

## Test matrix
Known provider, unknown provider, duplicate registration, case normalization, null/blank key, connector construction failure, and concurrent reads after startup registration.

## Senior-level review
Do not store API secrets in source or expose them in exception messages. Prefer immutable startup configuration and fail-fast validation. A connector interface should normalize provider-specific errors while preserving safe diagnostic codes. Factory selection is not a substitute for dependency injection or a full plugin lifecycle.

## Interview extensions
Compare factory, abstract factory, and DI container; support sandbox/live modes; design provider capability negotiation and credential rotation.
