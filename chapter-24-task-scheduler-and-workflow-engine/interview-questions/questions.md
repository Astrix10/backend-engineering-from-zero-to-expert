# Chapter 24 — Interview Questions: Task Scheduler and Workflow Engine

## Beginner
1. Differentiate a scheduler and workflow engine.
2. What is a task run?
3. Why should scheduled tasks be durable?
4. What is a lease?
5. Why are retries not the same as exactly-once execution?

## Intermediate
6. How do multiple workers claim tasks safely?
7. What happens when a worker crashes after claiming a task?
8. Why is lease renewal needed?
9. How do you model recurring schedules and time zones?
10. How should cancellation behave for queued and running tasks?

## Advanced
11. Explain fencing tokens and stale workers.
12. How do you design retry policy and dead-letter handling?
13. How do you model workflow compensation?
14. How do you prevent duplicate external side effects?
15. How do you handle task dependencies and fan-out/fan-in?

## Expert / Staff
16. Design a durable scheduler for millions of tasks per day.
17. How do you provide fairness across tenants and task priorities?
18. How do you recover from a database or queue outage without a thundering herd?
19. How do you evolve workflow definitions while old instances are running?
20. What observability is required for operators to debug stuck workflows?

## Scenarios
21. Worker A pauses past lease expiry; worker B claims and completes the task; A resumes. Prevent stale completion.
22. A workflow charges a card, then fails to provision service. Design compensation and recovery.
23. A recurring job is scheduled at 02:30 on the daylight-saving transition date. Define behavior.
