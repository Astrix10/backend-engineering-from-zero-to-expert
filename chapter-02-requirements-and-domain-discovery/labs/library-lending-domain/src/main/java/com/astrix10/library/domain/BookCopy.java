package com.astrix10.library.domain;

import java.util.Objects;
import java.util.UUID;

/** Represents one physical copy; availability belongs to a copy, not a title. */
public final class BookCopy {
    private final UUID id;
    private final String title;
    private BookCopyStatus status;

    /** Creates a copy in the AVAILABLE state. */
    public BookCopy(UUID id, String title) {
        this.id = Objects.requireNonNull(id, "id");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("title is required");
        this.title = title.trim();
        this.status = BookCopyStatus.AVAILABLE;
    }

    /** Marks this copy as borrowed; all other source states are rejected. */
    public void checkOut() {
        requireStatus(BookCopyStatus.AVAILABLE, "Only an available copy can be borrowed");
        status = BookCopyStatus.ON_LOAN;
    }

    /** Records the physical condition when a copy is returned. */
    public void checkIn(boolean damaged) {
        requireStatus(BookCopyStatus.ON_LOAN, "Only a borrowed copy can be returned");
        status = damaged ? BookCopyStatus.DAMAGED : BookCopyStatus.AVAILABLE;
    }

    /** Moves a non-borrowed copy to a terminal operational state. */
    public void markUnavailable(BookCopyStatus unavailableStatus) {
        Objects.requireNonNull(unavailableStatus, "unavailableStatus");
        if (unavailableStatus != BookCopyStatus.LOST && unavailableStatus != BookCopyStatus.WITHDRAWN
                && unavailableStatus != BookCopyStatus.DAMAGED) {
            throw new IllegalArgumentException("Status must be DAMAGED, LOST or WITHDRAWN");
        }
        if (status == BookCopyStatus.ON_LOAN) throw new DomainException("Return the copy before changing its condition");
        status = unavailableStatus;
    }

    private void requireStatus(BookCopyStatus expected, String message) {
        if (status != expected) throw new DomainException(message + "; current status is " + status);
    }

    /** Returns the copy identity. */
    public UUID id() { return id; }
    /** Returns the bibliographic title for this physical copy. */
    public String title() { return title; }
    /** Returns the current lifecycle state. */
    public BookCopyStatus status() { return status; }
}