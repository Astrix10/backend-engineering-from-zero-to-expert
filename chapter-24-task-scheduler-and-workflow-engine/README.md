# Chapter 24 — Task Scheduler and Workflow Engine

## Problem statement
Execute delayed, recurring, and multi-step tasks with durable state, retries, cancellation, dependencies, concurrency limits, and recovery after process failure.

## Distinguish scheduler and workflow
A scheduler decides when a task becomes eligible to run. A workflow engine coordinates a sequence/stateful process with dependencies, branching, compensation, and human/system waits. A scheduled task may start a workflow, but the concerns are not identical.

## Domain model
- TaskDefinition: type, handler identity, validated configuration, version.
- ScheduledTask: due time, schedule, timezone, next run, lifecycle.
- TaskRun: one execution attempt with status, lease, start/end, result/error.
- WorkflowInstance: durable process state and current step.
- StepDefinition: action, transition rules, retry policy.
- Dependency: prerequisite completion relation.
- Lease/claim: temporary ownership for worker execution.
- ExecutionContext: correlation, tenant, trace, and idempotency identity.

## Core correctness
- Durable enqueue and unique run identity.
- Atomic claim with lease expiry.
- Idempotent handlers or deduplicated side effects.
- Lease renewal and stale-worker fencing.
- Bounded retries with backoff and dead-letter/manual review.
- Explicit cancellation semantics.
- Timezone and daylight-saving rules for recurring schedules.
- Persisted workflow transitions and compensation.

## Concurrency
Multiple workers can compete for due tasks. Claim with database atomic update/locking or queue visibility semantics. Lease expiration permits recovery, but a paused stale worker may resume after another worker claims the task; use fencing tokens/version numbers to reject stale writes. Exactly-once execution is generally not achievable across arbitrary external side effects; design at-least-once processing with idempotency.

## Lab / acceptance criteria
Build a durable task runner with scheduled tasks, worker claims, lease renewal, retry policy, cancellation, and a two-step workflow with compensation. Test worker crash, duplicate delivery, lease expiry, stale worker, DST boundary, and poison task.


## Practical expansion
- [Practical workbook](practical-workbook.md)


## Runnable Java implementation
- [task-lease-scheduler Maven project](labs/task-lease-scheduler/README.md) — Java 21+ source and JUnit 5 tests.
