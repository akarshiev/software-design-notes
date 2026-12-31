# 09. Dependency Inversion Principle

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/09-dip/README.md)

## Problem and design

If registration opens an email connection directly, even a test for an invalid username may need provider configuration. Let the business rule describe what it needs from a sender. A real sender and a fake sender can both satisfy that agreement.

![Checkout -> ReceiptStore -> Saved list. Uses contract. Test implementation](../../images/09-dip-en.png)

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

1. `Checkout` takes a `ReceiptStore` through its constructor.
2. In the runnable demo, `saved::add` fulfills that interface by adding to a list.
3. Calling `pay(100)` with the student pricing rule records 90.
4. Passing the store in is dependency injection.
5. Relying on the save contract instead of a file or database type is dependency inversion.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build signup with a fake sender that records calls. A valid new signup records one message. Invalid input and duplicate signup record none. Replace the fake with a console sender without changing the signup rules.

## Worked problem: testing a failed save

A new receipt must be saved before checkout reports success. Give checkout a small storage interface and inject a fake that raises an error in `save`. Pay 27 units at the regular price. The test expects one attempted save of 27 and an error reported to the caller. Replace that fake with a recorder and expect a total of 27. The two tests describe the contract a future file or SQL adapter must honor. A real payment integration also needs an operation ID so retries can recover a previous outcome.

[Sources](../../SOURCES.md)
