package com.astrix10.library.domain;

/** Lifecycle states of an individually lendable physical book copy. */
public enum BookCopyStatus {
    AVAILABLE, ON_LOAN, DAMAGED, LOST, WITHDRAWN
}