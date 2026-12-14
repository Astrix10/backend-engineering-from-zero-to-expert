package com.astrix10.library.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Persistence port for loans; production adapters must enforce uniqueness transactionally. */
public interface LoanRepository {
    /** Finds a loan by its identity. */
    Optional<Loan> findById(UUID loanId);
    /** Returns all active loans for a member. */
    List<Loan> findActiveByMemberId(UUID memberId);
    /** Returns the active loan for a copy, if one exists. */
    Optional<Loan> findActiveByCopyId(UUID copyId);
    /** Persists a newly created or changed loan. */
    void save(Loan loan);
}