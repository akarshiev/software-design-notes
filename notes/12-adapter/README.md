# 12. Adapter

[Home](../../README.md) | [Uzbek](../../uz/notes/12-adapter/README.md)

## Notes

- Translate an existing interface into the client's expected contract.
- Preserve error semantics and convert units explicitly.

## Java example

```java
record SensorAdapter(LegacySensor sensor) implements Celsius {
    public double read() { return (sensor.fahrenheit() - 32) * 5 / 9; }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Adapt a Fahrenheit sensor to Celsius. Verify 32 F -> 0 C and 212 F -> 100 C; preserve sensor failures.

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
