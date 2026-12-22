# 14. Composite

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/14-composite/README.md)

## Problem and design

A file has a size. A directory has a size derived from its children, some of which may be directories themselves. If files and folders both answer `size`, callers can ask the root directly and let each node calculate its own part.

![Folder (30) -> Leaf (10), Folder (20). Direct child. Nested child](../../images/14-composite-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record Folder(List<Node> children) implements Node {
    Folder { children = List.copyOf(children); }
    public int size() { return children.stream().mapToInt(Node::size).reduce(0, Math::addExact); }
}
```

1. `Folder` copies its child list when constructed.
2. `size()` asks each `Node` for its size.
3. The leaf returns its stored value.
4. A nested folder repeats the calculation.
5. A 10-byte file and a nested directory of 20 bytes total 30.
6. `Math.addExact` reports a sum that exceeds the integer range.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a folder tree with an empty directory and nested files of 10 and 20 bytes. Verify totals of 0 and 30. If folders are editable, reject adding an ancestor as a child. If they are immutable, explain how your construction prevents a cycle.

[Sources](../../SOURCES.md)
