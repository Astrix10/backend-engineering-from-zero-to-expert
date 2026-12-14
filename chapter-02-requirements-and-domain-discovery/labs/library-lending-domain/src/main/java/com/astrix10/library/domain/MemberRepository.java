package com.astrix10.library.domain;

import java.util.Optional;
import java.util.UUID;

/** Persistence port for member accounts. */
public interface MemberRepository {
    /** Finds a member by identity. */
    Optional<Member> findById(UUID memberId);
}