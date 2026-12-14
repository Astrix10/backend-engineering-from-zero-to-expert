# Chapter 10 — Interview Questions: Service and API Design

## Beginner
1. What belongs in a controller and what belongs in an application service?
2. Why should API DTOs differ from persistence entities?
3. Explain HTTP safe and idempotent methods.
4. When should an API return 400, 401, 403, 404, 409, and 422?
5. What makes an API contract stable?

## Intermediate
6. Design an endpoint for creating a reservation with duplicate retry protection.
7. How do cursor and offset pagination differ?
8. How should validation be split between controller, application service, and domain?
9. How do you represent partial validation errors?
10. How do you avoid leaking internal exception details?

## Advanced
11. Design API versioning and deprecation for a mobile client ecosystem.
12. How do you guarantee idempotency under concurrent duplicate requests?
13. How should long-running operations be represented?
14. What are the trade-offs between resource-oriented and action-oriented endpoints?
15. How do you design filtering and sorting without exposing arbitrary database queries?

## Expert / Staff
16. Design a consistent error model across dozens of services owned by different teams.
17. A client times out after the server commits a payment. How should the API support safe recovery?
18. How would you evolve a field from a scalar to a structured object without breaking clients?
19. How do you protect an API from mass assignment and over-posting?
20. How would you review an API contract for security, operability, and long-term evolution?

## Scenarios
21. A reservation create request is retried simultaneously from two gateway instances. Define the contract and persistence strategy.
22. A search endpoint needs filters, sorting, and pagination across millions of records. What contract and constraints do you expose?
23. An API must support old mobile versions for 18 months. Propose an evolution strategy.
