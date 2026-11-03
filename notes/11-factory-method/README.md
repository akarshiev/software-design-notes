# 11. Factory Method

[Home](../../README.md) | [Uzbek](../../uz/notes/11-factory-method/README.md)

## Notes

- A creator defines an operation that produces a product; subclasses choose the product implementation.
- This differs from a simple factory function with a conditional.

## Java example

```java
static abstract class Exporter {
    abstract Document create();
    final String export() { return "export:" + create().render(); }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Create text and table exporters through different creators. Adding another creator must not change the shared export workflow.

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
