# 25. Architectural styles

[Home](../../README.md) | [Uzbek](../../uz/notes/25-styles/README.md)

## Notes

- Layers divide responsibilities; tiers describe deployment.
- Repository-based systems share a data store.
- Pipes and filters transform streams.
- Event systems require delivery semantics.
- Interpreters execute a language; process control uses feedback.

## Java example

```java
interface Filter { String apply(String input); }```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Compare layered and pipes-and-filters designs for data import. Specify invalid records, retries, partial failures, and two quality trade-offs.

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
