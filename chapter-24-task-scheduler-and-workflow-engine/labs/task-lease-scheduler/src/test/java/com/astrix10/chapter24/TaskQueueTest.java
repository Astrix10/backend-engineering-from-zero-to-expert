package com.astrix10.chapter24;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests lease ownership, expiry, and stale-worker protection. */
class TaskQueueTest {

    @Test
    void claimsAndReclaimsAfterLeaseExpiry() {
        TaskQueue queue = new TaskQueue();
        Instant now = Instant.parse("2026-01-01T00:00:00Z");
        queue.enqueue("work");

        TaskQueue.Task first = queue.claim(now, Duration.ofSeconds(10)).orElseThrow();
        assertTrue(queue.claim(now.plusSeconds(5), Duration.ofSeconds(10)).isEmpty());

        TaskQueue.Task second = queue.claim(
                now.plusSeconds(10), Duration.ofSeconds(10)).orElseThrow();

        assertEquals(first.id(), second.id());
        assertTrue(second.leaseToken() > first.leaseToken());
    }

    @Test
    void rejectsStaleLeaseReleaseAfterReclaim() {
        TaskQueue queue = new TaskQueue();
        Instant now = Instant.parse("2026-01-01T00:00:00Z");
        queue.enqueue("work");

        TaskQueue.Task first = queue.claim(now, Duration.ofSeconds(1)).orElseThrow();
        TaskQueue.Task second = queue.claim(
                now.plusSeconds(1), Duration.ofSeconds(1)).orElseThrow();

        assertThrows(IllegalStateException.class, () -> queue.release(first));
        queue.release(second);
        assertTrue(queue.claim(now.plusSeconds(2), Duration.ofSeconds(1)).isPresent());
    }

    @Test
    void rejectsInvalidLeaseDuration() {
        TaskQueue queue = new TaskQueue();
        assertThrows(IllegalArgumentException.class,
                () -> queue.claim(Instant.EPOCH, Duration.ZERO));
    }
}
