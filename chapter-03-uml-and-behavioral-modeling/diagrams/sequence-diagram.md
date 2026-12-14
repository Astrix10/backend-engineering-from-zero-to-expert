# Example — Borrow Sequence

    Member -> LendingAPI: borrow(copyId)
    LendingAPI -> LendingService: borrow(memberId, copyId)
    LendingService -> MemberRepository: findById(memberId)
    MemberRepository --> LendingService: Member
    LendingService -> BookCopyRepository: findById(copyId)
    BookCopyRepository --> LendingService: BookCopy
    LendingService -> LoanRepository: countActiveByMember(memberId)
    LoanRepository --> LendingService: active loan count
    LendingService -> LendingService: validate eligibility
    LendingService -> LoanRepository: save(new Loan)
    LendingService -> BookCopyRepository: markBorrowed(copyId)
    LendingService --> LendingAPI: Loan

This is a conceptual flow, not a concurrency-safe persistence protocol. A real implementation must define transaction boundaries and prevent simultaneous requests from borrowing the same copy.
