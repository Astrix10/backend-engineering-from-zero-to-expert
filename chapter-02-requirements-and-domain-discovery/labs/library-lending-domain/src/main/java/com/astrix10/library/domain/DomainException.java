package com.astrix10.library.domain;

/** Signals a business-rule violation or invalid domain transition. */
public class DomainException extends RuntimeException {
    /** Creates an exception with a message describing the rejected operation. */
    public DomainException(String message) { super(message); }
}