# 22. Strategy and Flyweight

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/22-strategy/README.md)

## Problem and design

Consider two different problems. A checkout needs interchangeable discount calculations. A map needs thousands of markers that reuse the same icon data. Strategy lets a caller select a behavior. Flyweight cuts duplication by sharing immutable data while keeping each marker's coordinates separate.

![Markers -> Icons -> Shared pin. Request by kind. Reuse value](../../images/22-strategy-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Icons {
    final Map<String, Icon> cache = new HashMap<>();
    Icon get(String kind) { return cache.computeIfAbsent(kind, Icon::new); }
}

static int studentTotal() {
    Pricing student = amount -> amount - amount / 10;
    return new Checkout(student, total -> {}).pay(100);
}
```

1. For Strategy, `Checkout` calls its supplied `Pricing` implementation.
2. Swap the function to change the total.
3. For Flyweight, `Icons.get("pin")` checks a map through `computeIfAbsent`.
4. The first call makes an icon, the second returns that same icon.
5. Keep each marker's coordinates outside the icon.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Use regular and student pricing on the same 100-unit order and verify 100 and 90. On a map, show two `pin` markers at different coordinates. Check that both refer to one icon and moving one marker leaves the other in place.

[Sources](../../SOURCES.md)
