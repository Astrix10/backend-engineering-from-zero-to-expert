# Practical Design Models — Domain Modeling and DDD Building Blocks

Subscription aggregate owns lifecycle and plan reference identity; BillingPolicy evaluates eligibility; repository persists aggregate roots; domain events are emitted after successful state change. Diagram activation and cancellation.

## Review checklist
- Is the model behavior-focused rather than table-focused?
- Are boundaries and ownership clear?
- Are failure and alternate flows represented?
- Do diagrams, tests and code use consistent vocabulary?
- Are operational and concurrency implications stated?