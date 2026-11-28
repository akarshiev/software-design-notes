# 20. Command

[Home](../../README.md) | [Uzbek](../../uz/notes/20-command/README.md)

## Notes

- Represent a request as an object.
- Separate invoker from receiver.
- Undo requires saved state or a valid inverse; not every action is reversible.

## Java example

```java
static final class Append {
    final StringBuilder target; final String text;
    int start; boolean executed;
    Append(StringBuilder target, String text) { this.target = target; this.text = text; }
    void execute() {
        if (executed) throw new IllegalStateException();
        start = target.length(); target.append(text); executed = true;
    }
    void undo() {
        if (!executed || !target.toString().equals(target.substring(0, start) + text))
            throw new IllegalStateException("undo requires reverse order");
        target.setLength(start); executed = false;
    }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Implement text append and undo. After two appends, undo reverses only the latest action; an empty history is safe.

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
