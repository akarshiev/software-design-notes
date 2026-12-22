# 03. Coupling, cohesion, and composition

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/03-coupling/README.md)

## Problem and design

Suppose changing the way an address is printed forces you to edit discount rules. The two concerns are coupled through a shared module. Cohesion asks whether the work inside a module belongs together. Put address formatting with other presentation rules and let the checkout coordinate a price calculation and a receipt save.

![Checkout -> Pricing, ReceiptStore. Calculates total. Saves total](../../images/03-coupling-en.png)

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

1. `Checkout` receives a `Pricing` object and a `ReceiptStore`.
2. It asks the first for a total, then passes that result to the second.
3. For 100 with a ten percent discount, the store receives 90.
4. Using collaborators this way is composition.
5. The checkout still depends on their contracts.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Create a checkout with local and regional delivery fees. For a 100-unit order, make local delivery total 105 and regional delivery total 112. Change the address display from one line to two and verify both totals stay the same.

[Sources](../../SOURCES.md)
