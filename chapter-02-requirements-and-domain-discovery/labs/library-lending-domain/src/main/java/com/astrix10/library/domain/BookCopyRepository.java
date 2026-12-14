package com.astrix10.library.domain;

import java.util.Optional;
import java.util.UUID;

/** Persistence port for individually lendable physical copies. */
public interface BookCopyRepository {
    /** Finds a physical copy by identity. */
    Optional<BookCopy> findById(UUID copyId);
    /** Persists a copy lifecycle change. */
    void save(BookCopy copy);
}