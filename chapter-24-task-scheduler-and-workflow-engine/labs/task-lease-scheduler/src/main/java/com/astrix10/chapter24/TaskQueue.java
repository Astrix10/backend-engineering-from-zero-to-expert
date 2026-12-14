package com.astrix10.chapter24;
import java.time.*; import java.util.*;
/** In-memory task queue demonstrating atomic claims and expiring worker leases. */
public final class TaskQueue {
 public record Task(UUID id,String payload,Instant leaseUntil){}
 private final Map<UUID,Task> tasks=new LinkedHashMap<>();
 /** Enqueues a task with a stable identity. */
 public synchronized UUID enqueue(String payload){if(payload==null||payload.isBlank())throw new IllegalArgumentException("payload required");UUID id=UUID.randomUUID();tasks.put(id,new Task(id,payload,null));return id;}
 /** Claims the first queued or lease-expired task for a worker lease duration. */
 public synchronized Optional<Task> claim(Instant now,Duration lease){Objects.requireNonNull(now);if(lease.isNegative()||lease.isZero())throw new IllegalArgumentException("lease must be positive");for(var e:tasks.entrySet()){Task t=e.getValue();if(t.leaseUntil()==null||!t.leaseUntil().isAfter(now)){Task claimed=new Task(t.id(),t.payload(),now.plus(lease));e.setValue(claimed);return Optional.of(claimed);}}return Optional.empty();}
 /** Returns task to the queue only when the caller presents the current lease token. */
 public synchronized void release(Task claimed){Task current=tasks.get(claimed.id());if(current==null||!Objects.equals(current.leaseUntil(),claimed.leaseUntil()))throw new IllegalStateException("Stale lease");tasks.put(claimed.id(),new Task(claimed.id(),claimed.payload(),null));}
}