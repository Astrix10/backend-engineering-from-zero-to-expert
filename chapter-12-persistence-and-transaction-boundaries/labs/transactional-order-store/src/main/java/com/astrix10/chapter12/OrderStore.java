package com.astrix10.chapter12;
import java.util.*;
/** Demonstrates a unit-of-work boundary for atomic in-memory order changes. */
public final class OrderStore {
 public record Order(UUID id,String status){public Order{Objects.requireNonNull(id);if(status==null||status.isBlank())throw new IllegalArgumentException("status required");}}
 private final Map<UUID,Order> committed=new HashMap<>();
 /** Executes work against a private snapshot and publishes it only on success. */
 public synchronized void transaction(java.util.function.Consumer<Map<UUID,Order>> work){Map<UUID,Order> snapshot=new HashMap<>(committed);work.accept(snapshot);committed.clear();committed.putAll(snapshot);}
 public synchronized Optional<Order> find(UUID id){return Optional.ofNullable(committed.get(id));}
}