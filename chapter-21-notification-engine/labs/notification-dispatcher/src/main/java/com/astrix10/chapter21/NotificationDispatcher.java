package com.astrix10.chapter21;
import java.util.*;
/** Dispatches a notification through a selected channel and records idempotency keys. */
public final class NotificationDispatcher {
 public interface Channel { void send(String recipient,String message); }
 private final Map<String,Channel> channels; private final Set<String> sentKeys=new HashSet<>();
 public NotificationDispatcher(Map<String,Channel> channels){this.channels=Map.copyOf(channels);}
 /** Sends once per idempotency key; duplicate keys return false without redispatch. */
 public synchronized boolean dispatch(String key,String channel,String recipient,String message){if(key==null||key.isBlank())throw new IllegalArgumentException("key required");if(sentKeys.contains(key))return false;Channel target=channels.get(channel);if(target==null)throw new IllegalArgumentException("unknown channel");target.send(recipient,message);sentKeys.add(key);return true;}
}