package com.astrix10.chapter20;
import java.time.*; import java.util.Objects;
/** Single-process token bucket limiter with injected time for deterministic tests. */
public final class TokenBucketLimiter {
 private final int capacity; private final double tokensPerNano; private final Clock clock; private double tokens; private Instant lastRefill;
 public TokenBucketLimiter(int capacity,double tokensPerSecond,Clock clock){if(capacity<1||tokensPerSecond<=0)throw new IllegalArgumentException("invalid bucket configuration");this.capacity=capacity;this.tokens=capacity;this.tokensPerNano=tokensPerSecond/1_000_000_000d;this.clock=Objects.requireNonNull(clock);this.lastRefill=clock.instant();}
 /** Attempts to consume one token after refilling based on elapsed monotonic-like clock time. */
 public synchronized boolean tryAcquire(){Instant now=clock.instant();long elapsed=Math.max(0,Duration.between(lastRefill,now).toNanos());tokens=Math.min(capacity,tokens+elapsed*tokensPerNano);lastRefill=now;if(tokens<1)return false;tokens-=1;return true;}
 public synchronized double availableTokens(){return tokens;}
}