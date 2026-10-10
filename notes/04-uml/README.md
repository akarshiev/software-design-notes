# 04. UML and model checking

[Home](../../README.md) | [Uzbek](../../uz/notes/04-uml/README.md)

## Notes

- Class diagrams show structure.
- Sequence diagrams show message ordering.
- State diagrams show states, events, and guards.
- Model checking explores a model against properties; ordinary tests do not prove all states safe.

## Java example

```java
enum Booking { NEW, CONFIRMED, CANCELLED }```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Draw class, sequence, and state diagrams for booking. Cancelled bookings cannot be confirmed; concurrent requests must not reserve one seat twice.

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
