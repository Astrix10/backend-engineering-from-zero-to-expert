# Chapter 20 — Interview Questions: Rate Limiter

## Beginner
1. What problem does a rate limiter solve?
2. Compare fixed window and sliding log.
3. Explain token bucket.
4. What is the difference between rate limiting and concurrency limiting?
5. Why return HTTP 429?

## Intermediate
6. Derive the token refill calculation.
7. Why use monotonic time for an in-process limiter?
8. How do you choose the rate-limit key?
9. What is the fixed-window boundary burst problem?
10. How should Retry-After be calculated?

## Advanced
11. Design a Redis-backed global token bucket.
12. Why must refill and consume be atomic?
13. Compare fail-open and fail-closed behavior during Redis outage.
14. How do you avoid unbounded limiter-key growth?
15. How do you support different costs per API operation?

## Expert / Staff
16. Design hierarchical limits across IP, user, tenant, and global service.
17. How do you prevent one tenant from consuming all capacity?
18. How would you handle multi-region rate limiting?
19. How do you observe limiter correctness and false positives?
20. How do you roll out new quota policies safely?

## Scenarios
21. Two application instances both allow a request that should exceed a global quota. Explain the race and fix.
22. A clock jumps backward in the local limiter. What happens and how should it be handled?
23. A Redis outage affects login and public catalogue APIs differently. Choose policies and justify.
