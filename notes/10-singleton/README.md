# 10. Singleton

[Home](../../README.md) | [Uzbek](../../uz/notes/10-singleton/README.md)

## Notes

- Control access to one instance within a defined scope.
- Mutable global state couples tests.
- A Java enum can represent a simple process-local singleton, not a distributed singleton.

## Java example

```java
enum Config { INSTANCE; public String mode() { return "demo"; } }```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Provide immutable process configuration. Repeated access returns the same instance and callers cannot mutate its settings.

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
