# Engineering Review — Plugin Registry

## Registry contract
Plugin identity must be unique and stable. Registration lifecycle, thread-safety, version compatibility, startup ordering, and failure isolation must be explicit. Do not allow untrusted plugin code to mutate registry internals.

## Lifecycle
```mermaid
stateDiagram-v2
    [*] --> DISCOVERED
    DISCOVERED --> VALIDATED
    VALIDATED --> REGISTERED
    VALIDATED --> REJECTED
    REGISTERED --> ACTIVE
    ACTIVE --> STOPPED
    REJECTED --> [*]
    STOPPED --> [*]
```

## Test matrix
Successful registration, duplicate key, invalid metadata, incompatible version, plugin initialization failure, concurrent lookup, shutdown, and isolation when one plugin fails.

## Senior-level review
A map is only the registry core. Add a typed extension contract, semantic version compatibility, capability metadata, lifecycle hooks, bounded resource ownership, and observability. Consider classloader isolation and security boundaries for third-party plugins; never treat plugin code as trusted merely because it is registered.

## Interview extensions
Design plugin discovery and hot reload; compare ServiceLoader with explicit DI registration; handle incompatible plugin versions safely.
