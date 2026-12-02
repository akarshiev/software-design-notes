# 21. Observer

[Home](../../README.md) | [Uzbek](../../uz/notes/21-observer/README.md)

## Notes

- Publish changes to subscribers without hardcoding their concrete types.
- Manage unsubscribe and listener lifetime.
- Define how listener failures affect delivery.

## Java example

```java
static final class News {
    final List<Consumer<String>> listeners = new ArrayList<>();
    void subscribe(Consumer<String> listener) { listeners.add(listener); }
    void unsubscribe(Consumer<String> listener) { listeners.remove(listener); }
    void publish(String text) {
        for (var listener : List.copyOf(listeners)) listener.accept(text);
    }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Notify a display and a log about weather changes. Both receive updates; an unsubscribed listener receives no later updates.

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
