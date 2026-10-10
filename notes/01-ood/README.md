# 01. Objects and responsibilities

[Home](../../README.md) | [Uzbek](../../uz/notes/01-ood/README.md)

## Notes

- Identify responsibilities before turning domain nouns into classes.
- CRC cards describe a class, its responsibilities, and collaborators.
- Entities have identity; value objects are compared by value.

## Java example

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
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Model library titles, physical copies, and loans. Two copies of one title can be borrowed independently; one copy cannot have two active loans.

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
