# 07. Liskov Substitution Principle

[Home](../../README.md) | [Uzbek](../../uz/notes/07-lsp/README.md)

## Notes

- Subtypes must preserve the parent contract.
- Do not strengthen preconditions or weaken postconditions.
- Unsupported inherited operations suggest an invalid hierarchy.

## Java example

```java
interface Movable { String move(); }```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Separate movable and flying vehicles. A bicycle must work through the movement contract without exposing an unsupported flight operation.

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
