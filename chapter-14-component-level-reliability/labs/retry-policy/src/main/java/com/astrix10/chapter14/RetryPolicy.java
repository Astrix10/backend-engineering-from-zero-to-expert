package com.astrix10.chapter14;
/** Computes bounded exponential retry delays without performing the retry itself. */
public final class RetryPolicy {
 private final int maxAttempts; private final long initialDelayMillis; private final long maxDelayMillis;
 public RetryPolicy(int maxAttempts,long initialDelayMillis,long maxDelayMillis){if(maxAttempts<1||initialDelayMillis<0||maxDelayMillis<initialDelayMillis)throw new IllegalArgumentException("invalid retry configuration");this.maxAttempts=maxAttempts;this.initialDelayMillis=initialDelayMillis;this.maxDelayMillis=maxDelayMillis;}
 /** Returns a capped exponential delay for a one-based attempt number. */
 public long delayMillis(int attempt){if(attempt<1||attempt>maxAttempts)throw new IllegalArgumentException("attempt outside configured range");long delay=initialDelayMillis;for(int i=1;i<attempt&&delay<maxDelayMillis;i++)delay=Math.min(maxDelayMillis,delay>Long.MAX_VALUE/2?maxDelayMillis:delay*2);return delay;}
 public int maxAttempts(){return maxAttempts;}
}