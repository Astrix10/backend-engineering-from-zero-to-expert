# Chapter 14 — Interview Questions: Component-Level Reliability

## Beginner
1. Why must every remote call have a timeout?
2. What failures are safe to retry?
3. What is exponential backoff with jitter?
4. Explain a circuit breaker.
5. What is a fallback and why can it be dangerous?

## Intermediate
6. Compare retry, timeout, bulkhead, and circuit breaker.
7. How do you prevent retry storms?
8. How do you handle HTTP 429 and Retry-After?
9. What is an unknown outcome and why is it important for payments?
10. How should a component expose degraded behavior?

## Advanced
11. How do you propagate deadlines across nested calls?
12. How do bulkheads protect thread and connection pools?
13. When is cached fallback data safe?
14. How do you combine retries with circuit breakers without creating pathological behavior?
15. How do you test a dependency outage?

## Expert / Staff
16. Design resilience policy for a checkout flow with inventory, payment, and shipping dependencies.
17. A service has a 99.9% SLO but retries increase tail latency. How do you tune it?
18. How do you set retry budgets across multiple layers?
19. How should resilience policy differ for reads, writes, and asynchronous jobs?
20. How do you distinguish dependency failure from local resource exhaustion?

## Scenarios
21. A payment request times out but the provider may have charged the card. What is the correct recovery?
22. One slow downstream causes all request threads to block. Propose a containment design.
23. A cached price is 20 minutes old during a provider outage. When can it be used?
