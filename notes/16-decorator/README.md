# 16. Decorator

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/16-decorator/README.md)

## Problem and design

A message can be bold, italic, or both. Creating a subclass for every combination quickly becomes cumbersome. A decorator accepts an object with the original interface, calls it, and adds one piece of behavior around the result.

![Plain -> Bold -> Wrapped text. Read inner text. Add markup](../../images/16-decorator-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record Bold(Text inner) implements Text {
    public String value() { return "<b>" + inner.value() + "</b>"; }
}
```

1. `Plain("hi")` returns `hi`.
2. `Bold` receives a `Text` and calls `inner.value()` to obtain that text.
3. It surrounds the result with `<b>` and `</b>`.
4. Because `Bold` also implements `Text`, an italic wrapper can wrap it again.
5. Reversing the wrapping order changes which markup is outside.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build plain, bold, and italic text. For `hi`, verify plain output, bold output `<b>hi</b>`, and nested output `<i><b>hi</b></i>`. Reverse the wrappers and show the different ordering.

[Sources](../../SOURCES.md)
