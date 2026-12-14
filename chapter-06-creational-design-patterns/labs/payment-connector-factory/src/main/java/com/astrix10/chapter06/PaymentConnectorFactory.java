package com.astrix10.chapter06;
import java.util.Map;
import java.util.Objects;
/** Selects a payment connector by provider key without exposing construction to callers. */
public final class PaymentConnectorFactory {
 public interface Connector { String provider(); }
 private final Map<String,Connector> connectors;
 /** Creates a factory from an immutable provider registry. */
 public PaymentConnectorFactory(Map<String,Connector> connectors){this.connectors=Map.copyOf(Objects.requireNonNull(connectors));}
 /** Returns the registered connector or fails clearly for an unsupported provider. */
 public Connector forProvider(String provider){if(provider==null||provider.isBlank())throw new IllegalArgumentException("provider required");Connector c=connectors.get(provider);if(c==null)throw new IllegalArgumentException("Unsupported provider: "+provider);return c;}
}