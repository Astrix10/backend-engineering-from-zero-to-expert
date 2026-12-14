package com.astrix10.library.application;

import com.astrix10.library.domain.*;
import java.time.Clock;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/** Coordinates borrow and return use cases without owning domain policy. */
public final class LendingApplicationService {
    private final MemberRepository members;
    private final BookCopyRepository copies;
    private final LoanRepository loans;
    private final BorrowingPolicy policy;
    private final Clock clock;

    /** Wires persistence ports, a borrowing policy and an injectable clock. */
    public LendingApplicationService(MemberRepository members, BookCopyRepository copies,
                                      LoanRepository loans, BorrowingPolicy policy, Clock clock) {
        this.members = Objects.requireNonNull(members, "members");
        this.copies = Objects.requireNonNull(copies, "copies");
        this.loans = Objects.requireNonNull(loans, "loans");
        this.policy = Objects.requireNonNull(policy, "policy");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    /**
     * Borrows one available physical copy.
     * The adapter layer must wrap copy and loan writes in one transaction and enforce
     * a unique active loan per copy; this method's synchronization is process-local only.
     */
    public synchronized Loan borrow(UUID memberId, UUID copyId) {
        Member member = members.findById(Objects.requireNonNull(memberId, "memberId"))
                .orElseThrow(() -> new DomainException("Member not found"));
        BookCopy copy = copies.findById(Objects.requireNonNull(copyId, "copyId"))
                .orElseThrow(() -> new DomainException("Book copy not found"));
        Instant now = clock.instant();
        policy.assertEligible(member, loans.findActiveByMemberId(memberId), now);
        if (loans.findActiveByCopyId(copyId).isPresent()) {
            throw new DomainException("Book copy already has an active loan");
        }
        copy.checkOut();
        Loan loan = new Loan(UUID.randomUUID(), memberId, copyId, now, now.plus(policy.loanPeriod()));
        copies.save(copy);
        loans.save(loan);
        return loan;
    }

    /** Returns an active loan and records whether the physical copy is damaged. */
    public synchronized void returnCopy(UUID loanId, boolean damaged) {
        Loan loan = loans.findById(Objects.requireNonNull(loanId, "loanId"))
                .orElseThrow(() -> new DomainException("Loan not found"));
        if (!loan.isActive()) throw new DomainException("Loan has already been returned");
        BookCopy copy = copies.findById(loan.copyId())
                .orElseThrow(() -> new DomainException("Book copy not found"));
        Instant now = clock.instant();
        loan.markReturned(now);
        copy.checkIn(damaged);
        copies.save(copy);
        loans.save(loan);
    }
}