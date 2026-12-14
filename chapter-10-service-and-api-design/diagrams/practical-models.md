# Practical Design Models — Service and API Design

Model HTTP adapter → application service → domain model → repository port. Sequence create order, duplicate idempotency key, validation failure and stale version conflict.

## Review checklist
- Is the model behavior-focused rather than table-focused?
- Are boundaries and ownership clear?
- Are failure and alternate flows represented?
- Do diagrams, tests and code use consistent vocabulary?
- Are operational and concurrency implications stated?