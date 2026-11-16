# 14. Composite

[Home](../../README.md) | [Uzbek](../../uz/notes/14-composite/README.md)

## Notes

- Treat leaves and groups through one contract.
- Recursive operations aggregate child results.
- Prevent cycles where the model requires a tree.

## Java example

```java
record Folder(List<Node> children) implements Node {
    Folder { children = List.copyOf(children); }
    public int size() { return children.stream().mapToInt(Node::size).sum(); }
}```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Calculate nested folder sizes. Files of 10 and 20 bytes total 30; an empty folder totals zero; reject cycles.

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
