# 05. Single Responsibility Principle

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/05-srp/README.md)

## Problem and design

A sales report can change when the finance team adjusts calculations, when a storage format changes, or when the report layout changes. Putting all three in one class makes each edit risk the other two. Give each policy a place where its related rules can change together.

![Checkout -> Pricing, ReceiptStore. Calculates total. Stores receipt](../../images/05-srp-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Checkout {
    private final Pricing pricing;
    private final ReceiptStore store;
    Checkout(Pricing pricing, ReceiptStore store) {
        this.pricing = pricing; this.store = store;
    }
    int pay(int amount) {
        if (amount < 0) throw new IllegalArgumentException("negative amount");
        int total = pricing.total(amount);
        store.save(total);
        return total;
    }
}
```

1. In the checkout example, `Pricing` calculates the amount and `ReceiptStore` saves it.
2. `Checkout.pay` coordinates the operation.
3. A fake store can record that it received 90, while a pricing test can call the calculation alone.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a report for sales of 25 and 75. Show a total of 100 in plain text and in a table. Simulate a failed save and demonstrate that the same calculation can still be tested independently.

[Sources](../../SOURCES.md)
