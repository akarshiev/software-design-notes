# 15. Proxy

[Home](../../README.md) | [Uzbek](../../uz/notes/15-proxy/README.md)

## Notes

- Control access to another object.
- Lazy loading, authorization, and caching have different responsibilities.
- Define cache invalidation and concurrency assumptions.

## Java example

```java
static final class LazyText implements Text {
    private Text real;
    int loads;
    public String value() {
        if (real == null) { real = new Plain("loaded"); loads++; }
        return real.value();
    }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Load an image only on first display. Construction performs zero loads; two displays perform one load.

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
