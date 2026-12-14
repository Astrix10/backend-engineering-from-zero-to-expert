# Chapter 23 — Interview Questions: Payment Engine

## Beginner
1. Why should money not use double?
2. Differentiate authorization and capture.
3. What is a payment attempt?
4. Why is payment state separate from order state?
5. What is an idempotency key?

## Intermediate
6. Design authorize, capture, void, and refund operations.
7. How do you model partial refunds?
8. What happens when a provider request times out?
9. How do you verify and deduplicate webhooks?
10. Why should provider SDK types not leak into the domain?

## Advanced
11. Design a payment state machine with unknown outcomes.
12. How do you prevent duplicate capture under concurrent requests?
13. Explain outbox/inbox usage in payment processing.
14. How do you reconcile local state with provider settlement reports?
15. How do you handle late and out-of-order callbacks?

## Expert / Staff
16. Design a multi-provider payment engine with deterministic routing and failover.
17. How do you maintain financial auditability and ledger correctness?
18. How do you handle a provider outage during checkout?
19. How would you support multi-currency and rounding rules?
20. How do you secure payment data and reduce PCI scope?

## Scenarios
21. Provider captures successfully but response is lost. The customer retries checkout. Walk through safe recovery.
22. Two refund requests arrive concurrently and exceed captured amount. Prevent over-refund.
23. A webhook says payment failed after a capture-success event was already processed. What should happen?
