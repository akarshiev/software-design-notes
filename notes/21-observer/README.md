# 21. Observer

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/21-observer/README.md)

## Problem and design

A temperature update may need to reach a display and an activity log. Hardcoding both calls into the sensor makes every new destination a sensor change. Let consumers register as observers. The publisher sends an update to its current list.

![News -> Display, Log. Publish update. Publish update](../../images/21-observer-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class News {
    final List<Consumer<String>> listeners = new ArrayList<>();
    void subscribe(Consumer<String> listener) { listeners.add(listener); }
    void unsubscribe(Consumer<String> listener) { listeners.remove(listener); }
    void publish(String text) {
        for (var listener : List.copyOf(listeners)) listener.accept(text);
    }
}
```

1. `subscribe` adds a listener.
2. `publish("a")` takes a snapshot of the list and calls each listener.
3. After `unsubscribe`, that listener is missing from the next snapshot and does not receive `b`.
4. In this synchronous demo a listener exception reaches the caller and interrupts delivery.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Subscribe a screen and a log. Publish 20 and verify both see it. Unsubscribe the screen, publish 21, and verify the screen still has 20 while the log has both updates. Describe what should happen if a subscriber raises an error.

## Read a second diagram

![UML roles in the Observer pattern](../../images/commons/Observer.svg)

Start from the subject. Find the operation that registers an observer, then trace a change through the notification call. Consider a listener that removes itself while the Java example is publishing. The snapshot fixes the recipient list for this delivery. The next publication uses the new list. This in-process pattern gives no durable delivery guarantee across a restart.

Image: WikiSolved, public domain. [Original on Wikimedia Commons](https://commons.wikimedia.org/wiki/File:Observer.svg) · Reading: *Design Patterns*, pp. 59-62.

[Sources](../../SOURCES.md)
