# 27. Product lines and architecture decisions

[Home](../../README.md) | [Uzbek](../../uz/notes/27-product-lines/README.md)

## Notes

- Product lines separate common capabilities from planned variation.
- Reference architectures guide a family of products.
- Team boundaries affect module communication.
- ADRs record context, alternatives, decisions, and consequences.

## Java example

```java
record Features(boolean scholarships, boolean semesters) {}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Design school and university variants. Identify two shared and two variable capabilities, invalid feature combinations, and one ADR.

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
