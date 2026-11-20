# 18. Chain of Responsibility

[Home](../../README.md) | [Uzbek](../../uz/notes/18-chain/README.md)

## Notes

- Handlers either process a request or pass it onward.
- Specify ordering, termination, and what happens when no handler accepts a request.

## Java example

```java
record Handler(int limit, Handler next) {
    String handle(int level) {
        if (level <= limit) return "handled:" + limit;
        return next == null ? "unhandled" : next.handle(level);
    }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Route support requests by difficulty. Exactly one suitable handler processes a request; unsupported requests produce an explicit result.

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
