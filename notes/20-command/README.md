# 20. Command

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/20-command/README.md)

## Problem and design

An editor needs to remember what the user did so Undo can reverse it later. Calling a method directly changes the document but leaves no record of how to reverse that change. A command object can keep the parameters and earlier state together.

![Before: hi -> After: hi! -> Restored: hi. Execute. Undo](../../images/20-command-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Append {
    final StringBuilder target; final String text;
    String before; boolean executed;
    Append(StringBuilder target, String text) { this.target = target; this.text = text; }
    void execute() {
        if (executed) throw new IllegalStateException();
        before = target.toString(); target.append(text); executed = true;
    }
    void undo() {
        if (!executed || !target.toString().equals(before + text))
            throw new IllegalStateException("undo requires reverse order");
        target.setLength(0); target.append(before); executed = false;
    }
}
```

1. `Append` receives the target text and characters to add.
2. `execute()` remembers the old text and appends the new characters.
3. `undo()` checks whether the buffer still matches the result of its own action, then restores the old snapshot.
4. With multiple commands, keep a history and undo the newest entry first.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Start with `hi`. Append `!` and then `?`. Verify `hi!?`, then undo twice to get `hi!` and `hi`. A third undo on empty history must leave `hi` unchanged and report that there is no command to undo.

[Sources](../../SOURCES.md)
