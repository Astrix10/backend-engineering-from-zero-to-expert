# Chapter 21 — Interview Questions: Notification Engine

## Beginner
1. Why separate notification intent from provider delivery?
2. What is the difference between provider acceptance and delivery?
3. What should a notification request contain?
4. Why are user preferences part of the domain?
5. What is a delivery attempt?

## Intermediate
6. Design channel and provider interfaces.
7. How do you prevent duplicate notifications?
8. How do you handle provider timeouts with unknown outcomes?
9. How should templates be versioned and localized?
10. How do you model retryable versus permanent failures?

## Advanced
11. Design an outbox-driven notification pipeline.
12. How do you enforce consent and quiet hours under retries?
13. How do you handle provider callbacks arriving out of order?
14. How do you implement channel fallback without duplicate delivery?
15. How do you isolate provider rate limits and failures?

## Expert / Staff
16. Design a multi-tenant notification engine supporting billions of notifications per month.
17. How do you guarantee auditability for regulatory notifications?
18. How do you handle preference changes after a notification is queued?
19. How would you design delivery prioritization and fair scheduling?
20. What does at-least-once mean for external notification delivery?

## Scenarios
21. The email provider times out after accepting a message. A retry may duplicate it. What do you do?
22. A user opts out after the event is queued but before delivery. Which policy wins?
23. SMS provider is rate-limited during a traffic spike. Design backpressure and recovery.
