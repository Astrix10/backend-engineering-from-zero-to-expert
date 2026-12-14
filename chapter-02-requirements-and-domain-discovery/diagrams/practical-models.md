# Practical Design Models — Requirements and Domain Discovery

Model a borrow request from Member through LendingApplicationService and BorrowingPolicy to BookCopy and LoanRepository. Include success, member-ineligible, copy-unavailable and persistence-conflict flows. Add a state model for BookCopy: AVAILABLE, ON_LOAN, DAMAGED, LOST, WITHDRAWN. Every diagram element must trace to a discovered rule.

## Review checklist
- Does the model represent business behavior rather than database tables?
- Are ownership and lifecycle boundaries clear?
- Are error and alternate flows visible?
- Do diagrams, names, tests and implementation tell the same story?
- Are concurrency and persistence concerns identified without hiding them inside an in-memory model?