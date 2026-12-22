# 15. Proxy

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/15-proxy/README.md)

## Problem and design

Opening a gallery might create hundreds of image objects even though the visitor only opens one. A proxy can look like the object the caller expects while delaying expensive work until the first request. Decide how long the loaded value may be reused.

![Caller -> LazyText -> Plain. Calls value(). Create on first read](../../images/15-proxy-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class LazyText implements Text {
    private Text real;
    int loads;
    public String value() {
        if (real == null) { real = new Plain("loaded"); loads++; }
        return real.value();
    }
}
```

1. `LazyText` implements `Text`.
2. On the first `value()` call, `real` is empty, so it creates `Plain` and increments `loads`.
3. On the second call it reuses `real`.
4. The demo counts 0 loads before any read and 1 after two reads.
5. This implementation assumes one thread.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a gallery image that loads on first display. Count 0 loads at construction and 1 after two displays. Simulate a failed initial load and document whether the next display retries.

[Sources](../../SOURCES.md)
