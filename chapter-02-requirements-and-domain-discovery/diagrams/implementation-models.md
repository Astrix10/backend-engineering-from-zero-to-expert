# Implementation Models — Library Lending

## Borrow use case

```mermaid
sequenceDiagram
    actor Member
    participant App as LendingApplicationService
    participant MR as MemberRepository
    participant CR as BookCopyRepository
    participant LR as LoanRepository
    participant Policy as BorrowingPolicy
    Member->>App: borrow(memberId, copyId)
    App->>MR: findById(memberId)
    MR-->>App: Member
    App->>CR: findById(copyId)
    CR-->>App: BookCopy
    App->>LR: findActiveByMemberId(memberId)
    LR-->>App: active loans
    App->>Policy: assertEligible(member, activeLoans, now)
    App->>LR: findActiveByCopyId(copyId)
    LR-->>App: empty
    App->>App: copy.checkOut(); create Loan
    App->>CR: save(copy)
    App->>LR: save(loan)
    App-->>Member: Loan confirmation
```

## Copy lifecycle

```mermaid
stateDiagram-v2
    [*] --> AVAILABLE
    AVAILABLE --> ON_LOAN: checkout
    ON_LOAN --> AVAILABLE: return undamaged
    ON_LOAN --> DAMAGED: return damaged
    AVAILABLE --> DAMAGED: inspection
    AVAILABLE --> LOST: report lost
    AVAILABLE --> WITHDRAWN: withdraw
    DAMAGED --> WITHDRAWN: retire
```

The model is intentionally a simplified teaching lifecycle. Reinstatement from DAMAGED/LOST and recovery of an ON_LOAN copy require additional confirmed business rules.

## Domain relationships

```mermaid
classDiagram
    class Member {
      +UUID id
      +String displayName
      +boolean active
    }
    class BookCopy {
      +UUID id
      +String title
      +BookCopyStatus status
      +checkOut()
      +checkIn(damaged)
    }
    class Loan {
      +UUID id
      +UUID memberId
      +UUID copyId
      +Instant borrowedAt
      +Instant dueAt
      +Instant returnedAt
      +isActive()
      +isOverdueAt(now)
    }
    class BorrowingPolicy {
      +assertEligible(member, activeLoans, now)
      +maximumActiveLoans()
      +loanPeriod()
    }
    Member "1" --> "0..*" Loan
    BookCopy "1" --> "0..*" Loan
    BorrowingPolicy ..> Member
    BorrowingPolicy ..> Loan
```

## Transaction note

The sequence shows application intent, not a distributed transaction guarantee. The copy state change and loan persistence must commit atomically in a production adapter. A database-level invariant is required to prevent concurrent service instances from creating two active loans for one copy.
