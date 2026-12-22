# 10. Singleton

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/10-singleton/README.md)

## Problem and design

A program may need one shared configuration for its entire run. If different objects load separate copies and can change them, they can disagree about the active mode. Decide the scope first. A Java enum constant gives this example a shared object within the loaded class.

![Callers -> Config.INSTANCE -> demo. Share one instance. Read mode](../../images/10-singleton-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
enum Config { INSTANCE; public String mode() { return "demo"; } }
```

1. `Config` declares `INSTANCE` as its only enum constant.
2. Two callers accessing `Config.INSTANCE` receive the same object.
3. `mode()` returns `demo`.
4. Since there is no operation to edit it, a caller cannot change what the next caller reads.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Provide immutable settings with mode `demo`. Read them from two parts of the program and verify both references point to the same instance. Explain how you would test a client with a different configuration.

[Sources](../../SOURCES.md)
