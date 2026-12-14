package com.astrix10.chapter20;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies token consumption and time-based refill without sleeping.
 */
class TokenBucketLimiterTest {

    @Test
    void refillsWithElapsedTime() {
        MutableClock clock = new MutableClock(Instant.EPOCH);
        TokenBucketLimiter limiter = new TokenBucketLimiter(2, 1, clock);

        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire());

        clock.advance(Duration.ofSeconds(1));

        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire());
        assertEquals(0.0, limiter.availableTokens(), 0.0001);
    }

    @Test
    void refillNeverExceedsBucketCapacity() {
        MutableClock clock = new MutableClock(Instant.EPOCH);
        TokenBucketLimiter limiter = new TokenBucketLimiter(2, 1, clock);

        clock.advance(Duration.ofHours(1));

        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire());
    }

    @Test
    void capacityIsInitiallyAvailable() {
        TokenBucketLimiter limiter =
                new TokenBucketLimiter(1, 1, Clock.systemUTC());

        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire());
    }

    /**
     * A controllable clock keeps refill tests deterministic and fast.
     */
    private static final class MutableClock extends Clock {
        private Instant currentInstant;

        private MutableClock(Instant initialInstant) {
            this.currentInstant = initialInstant;
        }

        private void advance(Duration duration) {
            currentInstant = currentInstant.plus(duration);
        }

        @Override
        public ZoneId getZone() {
            return ZoneId.of("UTC");
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }

        @Override
        public Instant instant() {
            return currentInstant;
        }
    }
}
