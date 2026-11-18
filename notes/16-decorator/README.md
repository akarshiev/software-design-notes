# 16. Decorator

[Home](../../README.md) | [Uzbek](../../uz/notes/16-decorator/README.md)

## Notes

- Wrap an object while preserving its contract.
- Combine behaviors at runtime.
- Wrapper ordering may affect the result.

## Java example

```java
record Bold(Text inner) implements Text {
    public String value() { return "<b>" + inner.value() + "</b>"; }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Combine bold, italic, and uppercase formatting. Demonstrate plain text, two wrappers, and an order-sensitive combination.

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
