# Chapter 23 — Answers and Explanations: Payment Engine

### 1. Money representation
Binary floating point cannot exactly represent many decimal fractions and can introduce rounding errors. Use integer minor units or BigDecimal with explicit scale, currency, and rounding mode. Currency-specific minor-unit rules must be modeled.

### 2. Authorization versus capture
Authorization reserves/approves funds subject to provider rules; capture requests collection/settlement. They may be separate operations or combined by provider. Do not assume authorization guarantees final settlement.

### 3. Payment attempt
A durable record of one interaction with a provider, including operation type, stable idempotency key, provider reference, request fingerprint, timestamps, and outcome. It allows retries and reconciliation without losing history.

### 4. Payment versus order
An order can be pending, partially fulfilled, cancelled, or refunded while payment has its own lifecycle. Conflating them causes invalid transitions and hides partial payment/refund cases. Coordinate them through application workflow/events.

### 5. Idempotency key
A stable identifier for one logical operation. Repeated requests with the same key and same payload return the original outcome rather than creating another charge. Reusing a key with different payload should be rejected.

### 6. Operations
Authorize creates an authorization attempt; capture references a valid authorization or provider-supported direct capture; void cancels unused authorization; refund creates a separate refund operation tied to a capture. Validate legal state and amount for each transition.

### 7. Partial refunds
Track cumulative successful/pending refund amounts against captured amount, with currency equality. Prevent concurrent requests from exceeding refundable balance using a transaction, lock, or conditional update. Keep each refund as a distinct record.

### 8. Provider timeout
Mark outcome UNKNOWN, not FAILED. Query provider or await signed callback/reconciliation using idempotency key/reference. Retry only with same provider idempotency semantics after determining safe behavior.

### 9. Webhooks
Verify signature against raw request body and timestamp/replay policy. Persist provider event ID under unique constraint before processing. Acknowledge after durable acceptance; process idempotently. Do not trust payload merely because it arrived at the endpoint.

### 10. Adapter boundary
Provider SDKs change and encode provider-specific errors/statuses. Adapter maps them to domain-level operations and normalized outcomes, keeping core model stable and testable.

### 11. State machine
Represent definite states and UNKNOWN/PENDING states explicitly. Transitions are validated and versioned. A timeout cannot move CAPTURED backward to FAILED. Keep operation-level state for authorization, capture, and refund rather than one overloaded status when partial workflows matter.

### 12. Concurrent capture
Use a versioned aggregate transition and unique capture operation key; transactionally claim capture intent before provider call. Only one logical capture should be created. Provider idempotency protects retries; reconciliation resolves uncertain responses.

### 13. Outbox/inbox
Outbox atomically persists payment intent/event with local state; worker sends provider command. Inbox/dedup table records webhook event identity and processing result. These patterns reduce dual-write and duplicate-processing gaps, but provider side effects still need idempotency and reconciliation.

### 14. Reconciliation
Import provider reports, match by provider reference, amount, currency, and operation ID, identify missing/extra/mismatched transactions, and create auditable correction workflows. Never silently overwrite payment history. Reconciliation is essential even with webhooks.

### 15. Late/out-of-order callbacks
Deduplicate event IDs and apply monotonic, valid transitions. Compare provider event sequence/version/timestamp where trustworthy, but do not rely on timestamp alone. Query provider for authoritative state when events conflict. Preserve raw event audit.

### 16. Multi-provider
Define domain-owned gateway port and capability metadata. Routing considers currency, region, tenant, payment method, cost, and health. Persist provider choice per attempt; failover is safe only before an unknown side effect or with shared idempotency guarantees. Never blindly charge a second provider after timeout.

### 17. Audit and ledger
Record immutable operation events and balanced ledger entries with currency and references. Use append-only records, unique operation IDs, reconciliation, access control, and retention. Corrections should be compensating entries, not edits to historical entries.

### 18. Provider outage
Use circuit breaker and bounded queues, expose pending/temporarily unavailable states, and avoid retry storms. If payment outcome is unknown, reconcile before alternate provider. Order workflow should reserve or release inventory according to explicit timeout policy.

### 19. Multi-currency
Represent amount with ISO currency and currency-specific scale. Define FX rate source/time and rounding policy, never add unlike currencies, and persist original and settlement amounts separately. Test zero-, two-, and three-decimal currencies as applicable.

### 20. Security and PCI
Use hosted fields/tokenization/provider tokens, never log PAN/CVV, encrypt sensitive references, restrict access, rotate secrets, and follow applicable PCI DSS scope requirements. Minimize systems that handle cardholder data; exact compliance obligations require qualified assessment.

### 21. Capture succeeded, response lost
Persist operation intent and stable idempotency key before call. Retry with same key or query provider; return pending while outcome unknown. Webhook/reconciliation marks captured once. Customer retry maps to same logical operation and must not create a second capture.

### 22. Concurrent refunds
Within a transaction lock/version payment or use conditional aggregate balance update; reserve pending refund amount as well as completed amount. Enforce database uniqueness for request IDs and ensure total successful+pending refunds cannot exceed captured amount.

### 23. Conflicting webhook
Do not regress state based on arrival order. Deduplicate, validate legal transitions, and query provider when contradictory. Preserve both event records and mark conflict for reconciliation. A confirmed capture generally cannot be erased by a later stale failure notification.
