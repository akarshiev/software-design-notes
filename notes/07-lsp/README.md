# 07. Liskov Substitution Principle

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/07-lsp/README.md)

## Problem and design

A route planner accepts anything that can move. If the base type also promises flight, a bicycle cannot fulfill that promise. A subtype must honor the guarantees callers rely on, including the inputs it accepts and what it returns or changes.

![Planner -> Movable -> Bicycle. Calls move(). Implemented by](../../images/07-lsp-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
interface Movable {
    String move();
}

interface Flying extends Movable {
    String fly();
}

record Bicycle() implements Movable {
    public String move() {
        return "ride";
    }
}
```

1. Call `move()` through `Movable`.
2. A `Bicycle` can implement that operation and return `ride`.
3. `Flying` adds `fly()` for clients with a stronger requirement.
4. A movement-only client can use a bicycle or a flying vehicle through the same contract.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Write one route planner that starts movement for a bicycle and a drone. Both calls must succeed through the same movement API. Add a flight-only operation that can use the drone without inventing a flight operation for the bicycle.

[Sources](../../SOURCES.md)
