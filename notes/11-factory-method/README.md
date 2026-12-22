# 11. Factory Method

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/11-factory-method/README.md)

## Problem and design

Text and table exports may follow the same workflow while producing different document objects. Putting format tests throughout the workflow makes every new format an edit to shared code. Factory Method gives the workflow a method to call and lets a subclass decide which product to create.

![Exporter.export() -> create() -> Document.render(). Ask subclass. Render product](../../images/11-factory-method-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
interface Document {
    String render();
}

static abstract class Exporter {
    abstract Document create();

    final String export() {
        Document document = create();
        return "export:" + document.render();
    }
}

static final class TextExporter extends Exporter {
    Document create() {
        return () -> "text";
    }
}
```

1. `export()` calls `create()` first.
2. When the object is `TextExporter`, its implementation returns a `Document` whose `render()` produces `text`.
3. The common workflow adds the prefix, producing `export:text`.
4. A table exporter can change the product without changing that workflow.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Implement text and table exporters. Show `export:text` and `export:table` through the common API. Add a third document type and verify the original two outputs while keeping the shared export workflow intact.

[Sources](../../SOURCES.md)
