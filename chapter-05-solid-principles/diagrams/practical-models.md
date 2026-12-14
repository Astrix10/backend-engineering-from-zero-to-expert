# Practical Design Models — SOLID Principles

Model CheckoutService depending on ShippingQuoteResolver and ShippingQuote interface, with carrier-specific implementations. Include unsupported-region and invalid-package outcomes. Document where OCP is valuable and where a simple conditional is clearer.

## Review checklist
- Does the model represent business behavior rather than database tables?
- Are ownership and lifecycle boundaries clear?
- Are error and alternate flows visible?
- Do diagrams, names, tests and implementation tell the same story?
- Are concurrency and persistence concerns identified without hiding them inside an in-memory model?