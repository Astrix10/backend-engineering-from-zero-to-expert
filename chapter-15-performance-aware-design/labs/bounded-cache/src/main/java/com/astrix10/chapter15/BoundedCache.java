package com.astrix10.chapter15;
import java.util.*;
/** Small access-ordered LRU cache with a strict positive capacity. */
public final class BoundedCache<K,V> {
 private final int capacity; private final LinkedHashMap<K,V> entries;
 public BoundedCache(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;this.entries=new LinkedHashMap<>(16,0.75f,true);}
 /** Adds or replaces a value and evicts the least recently used entry when full. */
 public synchronized void put(K key,V value){Objects.requireNonNull(key);Objects.requireNonNull(value);entries.put(key,value);if(entries.size()>capacity){K eldest=entries.keySet().iterator().next();entries.remove(eldest);}}
 /** Returns a value and updates its recency, or an empty optional on miss. */
 public synchronized Optional<V> get(K key){return Optional.ofNullable(entries.get(key));}
 public synchronized int size(){return entries.size();}
}