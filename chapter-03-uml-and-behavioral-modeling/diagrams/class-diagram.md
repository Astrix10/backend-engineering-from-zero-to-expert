# Example — Library Class Diagram

    Member --> LendingService
    LendingService --> BookCopyRepository
    LendingService --> LoanRepository
    Book "1" --> "many" BookCopy
    Loan --> MemberId
    Loan --> CopyId

Member owns eligibility rules; BookCopy owns availability state; Loan records the borrowing lifecycle; LendingService coordinates the use case. Persistence interfaces are shown at the application boundary when needed.
