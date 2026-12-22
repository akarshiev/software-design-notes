# 02. Abstraction and encapsulation

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/02-encapsulation/README.md)

## Problem and design

Suppose an order screen can assign a number directly to the warehouse balance. A typo could leave the balance at -3. The screen only needs to receive and ship items, so expose those operations. The rule that the balance must never be negative is an invariant, meaning a condition that must hold after every operation.

![Caller -> Stock -> Quantity. Requests a change. Updates after checks](../../images/02-encapsulation-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Stock {
    private int quantity;
    void receive(int n) {
        if (n <= 0) throw new IllegalArgumentException("positive quantity required");
        quantity = Math.addExact(quantity, n);
    }
    void ship(int n) {
        if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
        quantity -= n;
    }
    int quantity() { return quantity; }
}
```

1. `private` prevents other classes from assigning to `quantity`.
2. `receive(5)` checks the incoming amount and adds it.
3. `ship(2)` leaves 3, but `ship(4)` now fails before subtracting.
4. `quantity()` lets callers see the balance without editing it.
5. The public-facing choice of operations is the abstraction.
6. Combining hidden data and checks is encapsulation.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build an inventory counter. Receive 8 items and ship 3. Report 5. Then try receiving -2 and shipping 6. Reject both operations and show that the balance is still 5.

[Sources](../../SOURCES.md)
