# OOP Class Model

A simplified checkout domain:

    CheckoutService --> PaymentGateway (interface)
    CheckoutService --> DiscountPolicy (interface)
    CheckoutService --> Cart
    Cart *-- CartItem

Responsibilities:
- CheckoutService coordinates a use case and depends on abstractions.
- PaymentGateway and DiscountPolicy are variation points.
- Cart owns its items and exposes behavior rather than its mutable collection.
- Composition indicates that cart items are part of the cart model in this example.

This is an illustrative component model, not a complete payment architecture.
