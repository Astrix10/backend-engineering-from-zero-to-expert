package com.astrix10.library;

import com.astrix10.library.application.LendingApplicationService;
import com.astrix10.library.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class LendingApplicationServiceTest {
    private final UUID memberId = UUID.randomUUID();
    private final UUID copyId = UUID.randomUUID();
    private InMemoryMembers members;
    private InMemoryCopies copies;
    private InMemoryLoans loans;
    private LendingApplicationService service;
    private final Instant now = Instant.parse("2026-01-01T10:00:00Z");

    @BeforeEach
    void setUp() {
        members = new InMemoryMembers();
        copies = new InMemoryCopies();
        loans = new InMemoryLoans();
        members.data.put(memberId, new Member(memberId, "Ada", true));
        copies.data.put(copyId, new BookCopy(copyId, "Domain-Driven Design"));
        service = new LendingApplicationService(members, copies, loans,
                new BorrowingPolicy(2, Duration.ofDays(14)),
                Clock.fixed(now, ZoneOffset.UTC));
    }

    @Test
    void borrowsAvailableCopyAndSetsDueDate() {
        Loan loan = service.borrow(memberId, copyId);
        assertEquals(now, loan.borrowedAt());
        assertEquals(now.plus(Duration.ofDays(14)), loan.dueAt());
        assertEquals(BookCopyStatus.ON_LOAN, copies.data.get(copyId).status());
        assertTrue(loan.isActive());
    }

    @Test
    void rejectsSecondBorrowOfSameCopy() {
        service.borrow(memberId, copyId);
        assertThrows(DomainException.class, () -> service.borrow(memberId, copyId));
        assertEquals(1, loans.data.size());
    }

    @Test
    void rejectsInactiveMember() {
        members.data.put(memberId, new Member(memberId, "Ada", false));
        assertThrows(DomainException.class, () -> service.borrow(memberId, copyId));
        assertEquals(BookCopyStatus.AVAILABLE, copies.data.get(copyId).status());
    }

    @Test
    void rejectsMemberAtLoanLimit() {
        UUID otherCopy = UUID.randomUUID();
        copies.data.put(otherCopy, new BookCopy(otherCopy, "Another title"));
        service.borrow(memberId, copyId);
        service.borrow(memberId, otherCopy);
        UUID thirdCopy = UUID.randomUUID();
        copies.data.put(thirdCopy, new BookCopy(thirdCopy, "Third title"));
        assertThrows(DomainException.class, () -> service.borrow(memberId, thirdCopy));
    }

    @Test
    void returnMakesUndamagedCopyAvailable() {
        Loan loan = service.borrow(memberId, copyId);
        service.returnCopy(loan.id(), false);
        assertFalse(loan.isActive());
        assertEquals(BookCopyStatus.AVAILABLE, copies.data.get(copyId).status());
    }

    @Test
    void damagedReturnKeepsCopyUnavailable() {
        Loan loan = service.borrow(memberId, copyId);
        service.returnCopy(loan.id(), true);
        assertEquals(BookCopyStatus.DAMAGED, copies.data.get(copyId).status());
    }

    @Test
    void rejectsDuplicateReturn() {
        Loan loan = service.borrow(memberId, copyId);
        service.returnCopy(loan.id(), false);
        assertThrows(DomainException.class, () -> service.returnCopy(loan.id(), false));
    }

    @Test
    void rejectsMemberWithOverdueActiveLoan() {
        UUID previousCopyId = UUID.randomUUID();
        Loan overdue = new Loan(UUID.randomUUID(), memberId, previousCopyId,
                now.minus(Duration.ofDays(20)), now.minus(Duration.ofDays(1)));
        loans.data.put(overdue.id(), overdue);
        assertThrows(DomainException.class, () -> service.borrow(memberId, copyId));
    }

    @Test
    void rejectsUnknownMember() {
        assertThrows(DomainException.class, () -> service.borrow(UUID.randomUUID(), copyId));
    }

    private static final class InMemoryMembers implements MemberRepository {
        final Map<UUID, Member> data = new HashMap<>();
        public Optional<Member> findById(UUID id) { return Optional.ofNullable(data.get(id)); }
    }
    private static final class InMemoryCopies implements BookCopyRepository {
        final Map<UUID, BookCopy> data = new HashMap<>();
        public Optional<BookCopy> findById(UUID id) { return Optional.ofNullable(data.get(id)); }
        public void save(BookCopy copy) { data.put(copy.id(), copy); }
    }
    private static final class InMemoryLoans implements LoanRepository {
        final Map<UUID, Loan> data = new HashMap<>();
        public Optional<Loan> findById(UUID id) { return Optional.ofNullable(data.get(id)); }
        public List<Loan> findActiveByMemberId(UUID id) {
            return data.values().stream().filter(Loan::isActive).filter(l -> l.memberId().equals(id)).toList();
        }
        public Optional<Loan> findActiveByCopyId(UUID id) {
            return data.values().stream().filter(Loan::isActive).filter(l -> l.copyId().equals(id)).findFirst();
        }
        public void save(Loan loan) { data.put(loan.id(), loan); }
    }
}