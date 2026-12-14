package com.astrix10.chapter10;
/** Validated pagination input with a bounded page size. */
public record PageRequest(int page,int size) {
 /** Enforces zero-based pages and a safe maximum page size. */
 public PageRequest { if(page<0)throw new IllegalArgumentException("page must be >= 0");if(size<1||size>100)throw new IllegalArgumentException("size must be between 1 and 100"); }
 /** Calculates the offset using long arithmetic to avoid integer overflow. */
 public long offset(){return (long)page*size;}
}