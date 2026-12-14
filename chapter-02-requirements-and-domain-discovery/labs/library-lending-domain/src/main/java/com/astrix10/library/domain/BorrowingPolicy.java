package com.astrix10.library.domain;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

/** Encapsulates configurable member eligibility and loan-period decisions. */
public final class BorrowingPolicy {
    private final int maximumActiveLoans;
    private final Duration loanPeriod;

    /** Creates a policy with a positive active-loan limit and loan period. */
    public BorrowingPolicy(int maximumActiveLoans, Duration loanPeriod) {
        if (maximumActiveLoans < 1) throw new IllegalArgumentException("maximumActiveLoans must be positive");
        this.loanPeriod = Objects.requireNonNull(loanPeriod, "loanPeriod");
        if (loanPeriod.isZero() || loanPeriod.isNegative()) throw new IllegalArgumentException("loanPeriod must be positive");
        this.maximumActiveLoans = maximumActiveLoans;
    }

    /** Rejects inactive members, overdue accounts and members at their loan limit. */
    public void assertEligible(Member member, List<Loan> activeLoans, java.time.Instant now) {
        Objects.requireNonNull(member, "member");
        Objects.requireNonNull(activeLoans, "activeLoans");
        Objects.requireNonNull(now, "now");
        if (!member.isActive()) throw new DomainException("Member account is inactive");
        if (activeLoans.stream().anyMatch(loan -> loan.isOverdueAt(now))) {
            throw new DomainException("Member has an overdue loan");
        }
        if (activeLoans.size() >= maximumActiveLoans) throw new DomainException("Member has reached the active-loan limit");
    }

    /** Returns the configured maximum number of simultaneous active loans. */
    public int maximumActiveLoans() { return maximumActiveLoans; }
    /** Returns the configured loan duration. */
    public Duration loanPeriod() { return loanPeriod; }
}