# Practical Design Models — Concurrency and Thread Safety

Show concurrent callers contending for one final unit. Model the critical section and the invariant stockAvailable >= 0. Include timeout/interruption behavior and idempotent reservation lookup.

## Review checklist
- Is the model behavior-focused rather than table-focused?
- Are boundaries and ownership clear?
- Are failure and alternate flows represented?
- Do diagrams, tests and code use consistent vocabulary?
- Are operational and concurrency implications stated?