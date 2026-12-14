package com.astrix10.chapter22;
import java.util.*;
/** Allocates compatible free parking spots and guards release operations. */
public final class ParkingLot {
 public enum Vehicle { MOTORCYCLE, CAR, TRUCK }
 public record Ticket(UUID id,String spotId,Vehicle vehicle){}
 private final Map<String,Vehicle> spots; private final Map<String,Ticket> occupied=new HashMap<>();
 public ParkingLot(Map<String,Vehicle> spots){this.spots=Map.copyOf(spots);}
 /** Parks in the first free spot whose capacity class supports the vehicle. */
 public synchronized Ticket park(Vehicle vehicle){Objects.requireNonNull(vehicle);for(var e:spots.entrySet()){if(!occupied.containsKey(e.getKey())&&fits(e.getValue(),vehicle)){var t=new Ticket(UUID.randomUUID(),e.getKey(),vehicle);occupied.put(e.getKey(),t);return t;}}throw new IllegalStateException("No compatible spot available");}
 /** Releases a ticket only when it matches the active ticket for its spot. */
 public synchronized void release(Ticket ticket){Objects.requireNonNull(ticket);if(!ticket.equals(occupied.get(ticket.spotId())))throw new IllegalArgumentException("Ticket is not active");occupied.remove(ticket.spotId());}
 private boolean fits(Vehicle spot,Vehicle vehicle){return spot==Vehicle.TRUCK||spot==vehicle||(spot==Vehicle.CAR&&vehicle==Vehicle.MOTORCYCLE);}
 public synchronized int occupiedCount(){return occupied.size();}
}