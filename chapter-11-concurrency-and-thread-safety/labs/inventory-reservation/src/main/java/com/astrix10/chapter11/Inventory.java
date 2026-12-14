package com.astrix10.chapter11;
import java.util.concurrent.atomic.AtomicInteger;
/** Thread-safe inventory counter that never allows reservations below zero. */
public final class Inventory {
 private final AtomicInteger available;
 public Inventory(int initial){if(initial<0)throw new IllegalArgumentException("initial cannot be negative");available=new AtomicInteger(initial);}
 /** Atomically reserves one unit; returns false when stock is exhausted. */
 public boolean reserve(){while(true){int current=available.get();if(current==0)return false;if(available.compareAndSet(current,current-1))return true;}}
 /** Returns one unit to inventory. */ public void release(){available.incrementAndGet();}
 public int available(){return available.get();}
}