# Chapter 21 — Notification Engine: Design and Implementation

## Problem statement
Deliver business notifications through channels such as email, SMS, and push. Separate the business event from delivery mechanics and handle retries, preferences, templates, provider failures, and duplicate events.

## Requirements to clarify
- Trigger events and transactional versus promotional categories.
- User preferences, consent, quiet hours, and legal constraints.
- Channel fallback and priority.
- Delivery guarantee and acceptable delay.
- Template localization/versioning.
- Idempotency and deduplication scope.
- Provider rate limits, cost, and delivery receipts.

## Component model
- NotificationRequest: immutable intent with recipient, category, payload reference, and idempotency key.
- PreferencePolicy: determines permitted channels and suppression.
- TemplateRenderer: renders versioned localized content.
- ChannelProvider: port for email/SMS/push adapters.
- RoutingPolicy: selects provider/channel and fallback.
- DeliveryAttempt: durable attempt state, provider reference, timestamps, and error category.
- Outbox/queue: decouples business transaction from delivery worker.
- DeliveryStatusHandler: processes provider callbacks idempotently.

## State model
PENDING → CLAIMED → SENT_TO_PROVIDER → DELIVERED (if receipt available); or RETRY_SCHEDULED / FAILED_PERMANENT / SUPPRESSED. Provider acceptance is not the same as recipient delivery. Model unknown outcomes explicitly.

## Reliability
Use an outbox for atomic business event creation, durable queueing, bounded retries with jitter, provider idempotency where supported, deduplication, per-provider rate limits, and dead-letter review. Avoid claiming exactly-once delivery; aim for at-least-once processing with idempotent effects.

## Lab / acceptance criteria
Implement an order-confirmation notification flow with email and SMS adapters, preference checks, template versions, outbox, retries, duplicate callback handling, and delivery audit. Tests cover opt-out, provider timeout, duplicate event, rate limit, and partial channel failure.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [notification-dispatcher Maven project](labs/notification-dispatcher/README.md) — Java 21+ source and JUnit 5 tests.
