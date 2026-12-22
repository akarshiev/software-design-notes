# 18. Chain of Responsibility

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/18-chain/README.md)

## Problem and design

A support request may be simple enough for an operator or need a specialist. Instead of making the caller select a person, let each handler decide if it can help or should pass the request on. Define a result for the end of the chain.

![Level 2 -> Handler 1 -> Handler 3. First attempt. Pass on](../../images/18-chain-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record Handler(int limit, Handler next) {
    String handle(int level) {
        if (level <= limit) return "handled:" + limit;
        return next == null ? "unhandled" : next.handle(level);
    }
}
```

1. `Handler.handle` compares the request level with its limit.
2. A level-2 request exceeds limit 1, so the first handler calls `next`.
3. Limit 3 accepts it, returning `handled:3`.
4. If no handler can help and `next` is absent, the result is `unhandled`.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Chain handlers with limits 1, 3, and 5. Send requests of level 1, 2, and 6. Verify that the first handler processes the first request, the second processes the second request, and the last request is rejected explicitly.

[Sources](../../SOURCES.md)
