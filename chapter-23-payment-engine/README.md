# Chapter 23 — Payment Engine: Design and Implementation

## Problem statement
Model payment authorization, capture, void, refund, provider integration, idempotency, callbacks, reconciliation, and audit. Payment design must treat money movement as a stateful workflow with uncertain external outcomes.

## Domain concepts
- Money: amount plus currency; never use floating point for monetary arithmetic.
- Payment: business lifecycle and aggregate identity.
- PaymentAttempt: one provider interaction with stable idempotency key.
- Authorization: reservation of funds; distinct from capture.
- Capture: movement/settlement request according to provider semantics.
- Refund: separate lifecycle linked to original capture.
- PaymentMethodReference: token/reference, not raw card data.
- ProviderAdapter: maps domain commands/results to provider API.
- LedgerEntry: immutable financial record where accounting requirements apply.

## State modeling
Model authorization/capture/refund separately where provider semantics require it. Payment states may include CREATED, REQUIRES_ACTION, AUTHORIZED, CAPTURE_PENDING, CAPTURED, FAILED, VOIDED, PARTIALLY_REFUNDED, REFUNDED, and UNKNOWN. Define legal transitions and never infer finality from a timeout.

## Correctness requirements
- Idempotency per business operation and provider attempt.
- Persist intent before external call.
- Unknown-outcome reconciliation by provider reference/idempotency key.
- Verify webhook signatures and deduplicate event IDs.
- Enforce currency/amount constraints and refund ceiling.
- Append audit/ledger records; do not rewrite history.
- Separate payment state from order state.

## Transaction strategy
Do not hold a DB transaction open during provider network calls. Persist attempt, call provider, then record result. Use outbox for outbound commands and inbox/deduplication for callbacks. Reconcile unknown attempts and late/out-of-order events.

## Lab / acceptance criteria
Implement authorize, capture, void, partial refund, webhook processing, and reconciliation with a fake provider. Tests cover duplicate requests, timeout after provider success, duplicate/out-of-order webhooks, partial refunds, and concurrent capture/refund attempts. Use BigDecimal or integer minor units with explicit currency scale/rounding policy.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [payment-lifecycle Maven project](labs/payment-lifecycle/README.md) — Java 21+ source and JUnit 5 tests.
