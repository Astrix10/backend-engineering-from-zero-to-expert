# Practical Design Models — Structural Design Patterns

ApplicationService → ShippingFacade → Decorator → LegacyShippingAdapter → SDK. Show the separate serviceability cache path and mark the integration boundary.

## Review checklist
- Is the model behavior-focused rather than table-focused?
- Are boundaries and ownership clear?
- Are failure and alternate flows represented?
- Do diagrams, tests and code use consistent vocabulary?
- Are operational and concurrency implications stated?