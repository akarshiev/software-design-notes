# 06. Open/Closed Principle

[Home](../../README.md) | [Uzbek](../../uz/notes/06-ocp/README.md)

## Notes

- Design around a known axis of change.
- New behavior should extend that boundary without repeatedly editing stable policy.
- Not every conditional needs polymorphism.

## Java example

```java
interface Pricing { int total(int minorUnits); }```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Implement standard, student, and partner discounts. A 10 percent student discount maps 100 to 90; adding a policy must leave the calculator unchanged.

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
