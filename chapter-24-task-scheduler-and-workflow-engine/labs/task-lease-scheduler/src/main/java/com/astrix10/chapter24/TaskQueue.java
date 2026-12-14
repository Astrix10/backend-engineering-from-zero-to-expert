package com.astrix10.chapter24;

import java.time.Duration;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * In-memory task queue demonstrating atomic claims and fencing-token leases.
 *
 * <p>This implementation is process-local. A durable multi-node queue must
 * persist task state and perform claims with an atomic database operation.</p>
 */
public final class TaskQueue {

    /**
     * Immutable claim receipt. The lease token increases on every claim and
     * prevents a stale worker from releasing a task reclaimed by another worker.
     */
    public record Task(UUID id, String payload, Instant leaseUntil, long leaseToken) {
    }

    private final Map<UUID, Task> tasks = new LinkedHashMap<>();
    private final Map<UUID, Long> leaseGenerations = new LinkedHashMap<>();

    /** Enqueues a task with a stable identity. */
    public synchronized UUID enqueue(String payload) {
        if (payload == null || payload.isBlank()) {
            throw new IllegalArgumentException("payload required");
        }
        UUID id = UUID.randomUUID();
        tasks.put(id, new Task(id, payload, null, 0));
        leaseGenerations.put(id, 0L);
        return id;
    }

    /**
     * Claims the first queued or lease-expired task for a positive duration.
     *
     * @param now current time supplied by the caller
     * @param lease requested lease duration
     * @return a claim receipt, or empty when no task is available
     */
    public synchronized Optional<Task> claim(Instant now, Duration lease) {
        Objects.requireNonNull(now, "now");
        Objects.requireNonNull(lease, "lease");
        if (lease.isNegative() || lease.isZero()) {
            throw new IllegalArgumentException("lease must be positive");
        }

        for (Map.Entry<UUID, Task> entry : tasks.entrySet()) {
            Task current = entry.getValue();
            if (current.leaseUntil() == null || !current.leaseUntil().isAfter(now)) {
                long nextToken = leaseGenerations.merge(current.id(), 1L, Long::sum);
                Task claimed = new Task(
                        current.id(), current.payload(), now.plus(lease), nextToken);
                entry.setValue(claimed);
                return Optional.of(claimed);
            }
        }
        return Optional.empty();
    }

    /**
     * Releases a task only when the supplied receipt is the current lease.
     *
     * @param claimed claim receipt returned by {@link #claim(Instant, Duration)}
     */
    public synchronized void release(Task claimed) {
        Objects.requireNonNull(claimed, "claimed");
        Task current = tasks.get(claimed.id());
        if (current == null || current.leaseToken() != claimed.leaseToken()
                || !Objects.equals(current.leaseUntil(), claimed.leaseUntil())) {
            throw new IllegalStateException("Stale lease");
        }
        tasks.put(claimed.id(), new Task(
                claimed.id(), claimed.payload(), null, current.leaseToken()));
    }
}
