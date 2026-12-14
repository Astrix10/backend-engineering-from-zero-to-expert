package com.astrix10.chapter19;
import java.util.*;
/** O(1) average-time LRU cache backed by a hash map and doubly linked list. */
public final class LruCache<K,V> {
 private final int capacity; private final Map<K,Node<K,V>> index=new HashMap<>(); private final Node<K,V> head=new Node<>(null,null),tail=new Node<>(null,null);
 private static final class Node<K,V>{K key;V value;Node<K,V> prev,next;Node(K k,V v){key=k;value=v;}}
 public LruCache(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;head.next=tail;tail.prev=head;}
 /** Returns and promotes an entry, or null when absent. */
 public synchronized V get(K key){Node<K,V> n=index.get(key);if(n==null)return null;unlink(n);linkAfterHead(n);return n.value;}
 /** Inserts or updates an entry and evicts the least recently used entry if needed. */
 public synchronized void put(K key,V value){Objects.requireNonNull(key);Objects.requireNonNull(value);Node<K,V> n=index.get(key);if(n!=null){n.value=value;unlink(n);linkAfterHead(n);return;}n=new Node<>(key,value);index.put(key,n);linkAfterHead(n);if(index.size()>capacity){Node<K,V> lru=tail.prev;unlink(lru);index.remove(lru.key);}}
 private void unlink(Node<K,V> n){n.prev.next=n.next;n.next.prev=n.prev;}
 private void linkAfterHead(Node<K,V> n){n.next=head.next;n.prev=head;head.next.prev=n;head.next=n;}
 public synchronized int size(){return index.size();}
}