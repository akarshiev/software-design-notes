# 22. Strategy and Flyweight

[Home](../../README.md) | [Uzbek](../../uz/notes/22-strategy/README.md)

## Notes

- Strategy encapsulates interchangeable algorithms.
- Flyweight shares immutable intrinsic state while callers retain extrinsic state.
- Never share per-user mutable data accidentally.

## Java example

```java
static final class Icons {
    final Map<String, Icon> cache = new HashMap<>();
    Icon get(String kind) { return cache.computeIfAbsent(kind, Icon::new); }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Share map icons by kind while keeping coordinates separate. Equal kinds reuse one icon; marker coordinates remain independent.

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
