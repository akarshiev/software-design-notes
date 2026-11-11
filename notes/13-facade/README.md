# 13. Facade

[Home](../../README.md) | [Uzbek](../../uz/notes/13-facade/README.md)

## Notes

- Offer a simpler entry point to a subsystem.
- Define partial failure handling explicitly.
- A facade simplifies access; an adapter makes interfaces compatible.

## Java example

```java
record ExportFacade(Exporter exporter, ReceiptStore audit) {
    String run() { String result = exporter.export(); audit.save(result.length()); return result; }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Coordinate transport, hotel, and notification services. Specify compensation when the hotel fails after transport is booked.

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
