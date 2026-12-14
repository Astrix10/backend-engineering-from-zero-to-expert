# Chapter 21 — Answers and Explanations: Notification Engine

### 1. Intent versus delivery
Business code should express that an order confirmation is required, not know provider SDKs, retries, or channel formatting. The engine owns delivery policy and adapters.

### 2. Acceptance versus delivery
Provider acceptance means the provider accepted the request for processing. Delivery means the recipient endpoint received it, often inferred from callback/status. These are distinct states and delivery receipts may be delayed or unavailable.

### 3. Request contents
Include stable notification ID/idempotency key, recipient identity/reference, category, event context or payload reference, locale, requested channels/policy, and creation time. Avoid storing unnecessary sensitive content in queues.

### 4. Preferences and consent
They are business/legal rules that determine whether a channel/category is allowed. Check at enqueue and again near send if policy requires honoring latest preferences. Keep consent evidence auditable.

### 5. Delivery attempt
A durable record of one provider interaction: provider, channel, attempt number, start/end time, outcome category, provider reference, and safe diagnostic data.

### 6. Interfaces
Define a ChannelProvider with capability metadata and send(NotificationMessage, idempotencyKey) returning a normalized result. Use adapters for each vendor and separate rendering/routing from transport.

### 7. Duplicate prevention
Assign stable notification identity and enforce a unique constraint for the business event/category/recipient. Consumers should be idempotent. Provider idempotency helps but is not universally supported; retain provider references for reconciliation.

### 8. Timeout unknown outcome
Do not assume the provider failed. Query provider status if possible, reuse the same idempotency key, or mark UNKNOWN and reconcile before another send. If duplicate delivery is acceptable, document it and avoid false exactly-once claims.

### 9. Templates
Version templates immutably and store template ID/version with the notification intent or render result. Localize by locale with fallback rules. Test missing variables and escaping. Keep transactional content distinct from marketing content.

### 10. Failure categories
Retry transient network/5xx/429 with bounded backoff; do not retry invalid recipient, consent denial, unsupported channel, or malformed template without correction. Unknown outcomes need reconciliation rather than ordinary retry.

### 11. Outbox pipeline
Business transaction writes state and outbox record atomically. Relay publishes to durable queue. Worker claims notification, checks preferences, renders, sends, records attempt, and schedules retry. Use inbox/deduplication and dead-letter workflows.

### 12. Consent and quiet hours
Evaluate policy at enqueue for early suppression and immediately before provider send to respect changed preferences/quiet hours. Define behavior for already in-flight sends; cancellation may not be possible once provider accepted. Record policy decision and timestamp.

### 13. Out-of-order callbacks
Store provider event IDs and deduplicate. Apply a state transition only if valid under a monotonic transition policy; a late queued event must not regress DELIVERED to SENT. Retain raw event metadata securely for audit.

### 14. Channel fallback
Define whether fallback occurs only on definite failure or also unknown outcome. If unknown, fallback can create duplicates across channels. Use a notification-level state machine and policy; do not equate provider timeout with definite non-delivery.

### 15. Isolation
Use per-provider bounded concurrency, rate limits, circuit breakers, and queues. A slow SMS provider must not block email workers. Track provider health and apply routing policy.

### 16. Large-scale multi-tenant design
Partition durable work by tenant/priority, use event-driven ingestion, sharded queues, provider-specific worker pools, and tenant quotas. Persist audit/attempt records, use idempotent consumers, and enforce consent. Scale rendering and delivery independently; manage retention, PII, and cost controls.

### 17. Regulatory audit
Persist who/what/when/why, consent snapshot/reference, template version, rendered content hash or approved content record, provider, attempts, and delivery receipts. Apply access controls, retention, encryption, and tamper-evident audit where required.

### 18. Preference change after enqueue
For marketing and user-controlled notifications, latest preference should generally win at send time. For legally required or critical transactional notices, policy may differ. Define precedence by category and record the decision; never rely on a stale queue-time snapshot alone.

### 19. Prioritization/fairness
Use priority queues with aging, per-tenant quotas, weighted fair scheduling, and reserved capacity for critical messages. Prevent starvation of low priority work and cap urgent priority abuse.

### 20. At-least-once
The system may process the same intent more than once after crashes/retries. Idempotency can prevent duplicate internal records, but external delivery may still duplicate if provider lacks idempotency/status lookup. State the real guarantee precisely.

### 21. Provider timeout
Reuse a provider idempotency key and query status if supported. Otherwise record unknown outcome and reconcile via callback/report before retry. If business accepts duplicate email risk, make that an explicit policy decision.

### 22. Opt-out after enqueue
For preference-controlled categories, re-check before sending and suppress if opted out. A message already accepted by provider may not be retractable. Persist suppression reason and honor mandatory-notice exceptions only if legally approved.

### 23. SMS rate limit
Respect Retry-After, queue with delayed retries, enforce provider-specific token bucket and bounded concurrency, and apply tenant fairness. Do not spin retry loops. Monitor queue age and define expiry for time-sensitive messages.
