# 19. State

[Home](../../README.md) | [Uzbek](../../uz/notes/19-state/README.md)

## Notes

- Behavior depends on the current state.
- Guards constrain transitions.
- Small state machines can use an enum; larger ones may delegate to state objects.

## Java example

```java
enum OrderState {
    NEW, PAID, SHIPPED;
    OrderState pay() {
        if (this != NEW) throw new IllegalStateException();
        return PAID;
    }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Model new, paid, shipped, and cancelled orders. Reject cancellation after shipping; repeated payment must not create a second charge.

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
