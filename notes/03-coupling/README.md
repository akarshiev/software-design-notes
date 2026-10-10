# 03. Coupling, cohesion, and composition

[Home](../../README.md) | [Uzbek](../../uz/notes/03-coupling/README.md)

## Notes

- Cohesion measures how closely a module's responsibilities belong together.
- Coupling describes dependencies.
- Composition delegates behavior without inheriting implementation details.

## Java example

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
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Separate order pricing, address formatting, and delivery policies. Changing the address format must not affect pricing.

- Choose any programming language. No starter code is required.
- Treat every stated behavior as an acceptance criterion.
- Submit code, execution instructions, and at least three checks covering success, boundary, and failure cases. Include requested diagrams.
- Explain your design in 5-8 sentences, including one trade-off.
- Extension: introduce a new requirement and predict which modules must change.

## Self-check

- Which change becomes easier?
- What complexity does this design introduce?
- Are invariants preserved after failure?

[Sources](../../SOURCES.md)
