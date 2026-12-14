# Practical Design Models — Clean Code and Object Collaboration

Model OrderApplicationService collaborating with OrderValidator, PricingPolicy, InventoryPort, PaymentPort, OrderRepository and NotificationPort. Show the success path and the payment-failure path. Identify which collaborator owns each decision and side effect.

## Review checklist
- Does the model represent business behavior rather than database tables?
- Are ownership and lifecycle boundaries clear?
- Are error and alternate flows visible?
- Do diagrams, names, tests and implementation tell the same story?
- Are concurrency and persistence concerns identified without hiding them inside an in-memory model?