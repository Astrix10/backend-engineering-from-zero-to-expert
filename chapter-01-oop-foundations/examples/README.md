# Chapter 01 — Worked Java Examples

These examples are deliberately small enough to reason about, but each demonstrates a design decision. Use Java 21+.

## Example 1 — Encapsulation: protect a reservation invariant

Invariant: seats must be positive, and a cancelled reservation cannot be confirmed.

~~~java
enum ReservationStatus { REQUESTED, CONFIRMED, CANCELLED }

final class Reservation {
    private final String id;
    private final int seats;
    private ReservationStatus status = ReservationStatus.REQUESTED;

    Reservation(String id, int seats) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id required");
        if (seats <= 0) throw new IllegalArgumentException("seats must be positive");
        this.id = id;
        this.seats = seats;
    }

    void confirm() {
        requireStatus(ReservationStatus.REQUESTED);
        status = ReservationStatus.CONFIRMED;
    }

    void cancel() {
        requireStatus(ReservationStatus.REQUESTED);
        status = ReservationStatus.CANCELLED;
    }

    private void requireStatus(ReservationStatus expected) {
        if (status != expected) {
            throw new IllegalStateException("Expected " + expected + " but was " + status);
        }
    }

    String id() { return id; }
    int seats() { return seats; }
    ReservationStatus status() { return status; }
}
~~~

Discussion: state is private; transitions are explicit; the constructor rejects invalid values. Consider whether confirmed reservations may be cancelled in your actual domain. Never infer lifecycle rules from class names alone.

## Example 2 — Composition and Strategy: pricing policy

~~~java
import java.math.BigDecimal;

interface PricingPolicy {
    BigDecimal finalPrice(BigDecimal subtotal);
}

final class NoDiscount implements PricingPolicy {
    public BigDecimal finalPrice(BigDecimal subtotal) { return subtotal; }
}

final class PercentageDiscount implements PricingPolicy {
    private final BigDecimal rate;

    PercentageDiscount(BigDecimal rate) {
        if (rate == null || rate.signum() < 0 || rate.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("rate must be between 0 and 1");
        }
        this.rate = rate;
    }

    public BigDecimal finalPrice(BigDecimal subtotal) {
        if (subtotal == null || subtotal.signum() < 0) {
            throw new IllegalArgumentException("subtotal must be non-negative");
        }
        return subtotal.multiply(BigDecimal.ONE.subtract(rate));
    }
}

final class Checkout {
    private final PricingPolicy pricingPolicy;
    Checkout(PricingPolicy pricingPolicy) {
        this.pricingPolicy = java.util.Objects.requireNonNull(pricingPolicy);
    }
    BigDecimal quote(BigDecimal subtotal) {
        return pricingPolicy.finalPrice(subtotal);
    }
}
~~~

Trade-off: Strategy is useful when pricing rules vary independently or are selected at runtime. If there is one permanent formula, a separate interface and class may add needless indirection.

## Example 3 — Defensive copying

~~~java
import java.util.List;

final class ShoppingCart {
    private final List<String> itemIds;

    ShoppingCart(List<String> itemIds) {
        this.itemIds = List.copyOf(itemIds);
    }

    List<String> itemIds() {
        return itemIds;
    }
}
~~~

Try mutating the source list after construction and the returned list after calling itemIds(). Neither operation should change the cart's internal collection.

## Example 4 — Tell, don't ask

Less safe: a service reads an account balance, calculates a new value, then calls a setter. This duplicates the account's rule outside the account.

Prefer: the application service calls account.withdraw(amount). The account owns the invariant; the application service owns orchestration.

## Example 5 — Unit test with JUnit 5

~~~java
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class BankAccountTest {
    @Test
    void withdrawReducesBalance() {
        BankAccount account = new BankAccount("A-1", new BigDecimal("100.00"));
        account.withdraw(new BigDecimal("30.00"));
        assertEquals(0, account.getBalance().compareTo(new BigDecimal("70.00")));
    }

    @Test
    void rejectsWithdrawalBeyondBalance() {
        BankAccount account = new BankAccount("A-1", new BigDecimal("20.00"));
        assertThrows(IllegalStateException.class,
                () -> account.withdraw(new BigDecimal("21.00")));
        assertEquals(0, account.getBalance().compareTo(new BigDecimal("20.00")));
    }
}
~~~

For a runnable project, place production types under src/main/java, tests under src/test/java, and configure JUnit Jupiter in Maven. Keep examples independent rather than putting multiple public top-level classes in one Java file.
