# 08. Interface Segregation Principle

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/08-isp/README.md)

## Problem and design

A printing application needs a print operation. If its device interface also requires scanning, a print-only device has to implement an operation it cannot support. Separate capabilities when different callers need different sets of operations.

![Client -> Movable, Flying. Movement client. Flight client](../../images/08-isp-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
interface Movable {
    String move();
}

interface Flying extends Movable {
    String fly();
}
```

1. The route planner can request `Movable` and call `move()`.
2. The flight planner can request `Flying` and call `fly()`.
3. A bicycle implements the first capability only.
4. In a printer example, a multifunction device would implement both the printing and scanning interfaces.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Model a printer, a scanner, and a multifunction device. The print screen uses the printer and multifunction device. The scan screen uses the scanner and multifunction device. Show how the two screens request only the capability they use.

[Sources](../../SOURCES.md)
