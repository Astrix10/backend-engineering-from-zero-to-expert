# Engineering Review — Library Lending Domain

## Domain invariants
Only active members may borrow. An overdue active loan blocks borrowing. A member cannot exceed the policy's active-loan limit. A physical copy can have at most one active loan and only an AVAILABLE copy can be checked out. A returned damaged copy becomes DAMAGED; otherwise it becomes AVAILABLE. Due time must follow checkout time; duplicate return is rejected.

## Collaboration
```mermaid
sequenceDiagram
    participant API as Lending caller
    participant S as LendingApplicationService
    participant M as MemberRepository
    participant C as BookCopyRepository
    participant L as LoanRepository
    API->>S: checkout(memberId, copyId, now)
    S->>M: find member
    S->>L: find active loans / overdue status
    S->>C: load copy
    S->>S: evaluate BorrowingPolicy
    S->>L: save new Loan
    S->>C: mark copy loaned
    S-->>API: loan receipt
```

## Test matrix
Inactive member, overdue loan, maximum active loans, unavailable copy, duplicate active loan, due-date boundary, duplicate return, damaged return, missing repository record, and repository failure. Verify no partial state change on failure.

## Senior-level review
Repository interfaces alone do not create atomicity. Persist checkout and copy status in one database transaction; enforce one active loan per copy with a unique/partial unique constraint or equivalent locking strategy. Add optimistic versioning for concurrent updates, transaction retries for serialization conflicts, audit events, and an outbox if notifications are emitted.

## Interview extensions
Define aggregate boundaries; decide whether Loan or BookCopy owns checkout; prevent double checkout across two service instances; explain transaction isolation and idempotent checkout requests.
