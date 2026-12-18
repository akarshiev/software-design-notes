# 26. Quality attributes and ATAM

[Home](../../README.md) | [Uzbek](../../uz/notes/26-quality/README.md)

## Notes

- Write measurable quality scenarios with stimulus, environment, affected element, response, and measure.
- ATAM identifies risks, sensitivity points, and trade-offs.
- It is not an automatic scoring tool.

## Java example

```java
record LatencyScenario(int concurrentUsers, int p95Millis) {}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Compare two booking architectures under load and service failure. State concurrency, a latency percentile, risks, and a measurement plan.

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
