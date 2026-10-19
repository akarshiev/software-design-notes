# 08. Interface Segregation Principle

[Home](../../README.md) | [Uzbek](../../uz/notes/08-isp/README.md)

## Notes

- Clients should depend only on capabilities they use.
- Split interfaces around client needs rather than mechanically creating one interface per method.

## Java example

```java
interface Movable { String move(); }```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Model printers, scanners, and multifunction devices. A printer must not implement an empty or failing scan operation.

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
