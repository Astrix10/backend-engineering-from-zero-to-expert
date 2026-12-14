package com.astrix10.chapter16;
import java.util.*;
/** Registry for named plugins with duplicate-key protection. */
public final class PluginRegistry<T> {
 private final Map<String,T> plugins=new HashMap<>();
 /** Registers a plugin exactly once under a stable nonblank key. */
 public synchronized void register(String key,T plugin){if(key==null||key.isBlank())throw new IllegalArgumentException("key required");Objects.requireNonNull(plugin);if(plugins.putIfAbsent(key,plugin)!=null)throw new IllegalStateException("Plugin already registered: "+key);}
 /** Resolves a plugin by key. */
 public synchronized T require(String key){T plugin=plugins.get(key);if(plugin==null)throw new NoSuchElementException("Plugin not found: "+key);return plugin;}
 /** Returns a stable snapshot of registered plugin keys. */
 public synchronized Set<String> keys(){return Set.copyOf(plugins.keySet());}
}