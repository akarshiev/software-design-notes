# 17. Template Method

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/17-template-method/README.md)

## Problem and design

An import workflow may always read, validate, then save, even when file formats differ. Copying the entire workflow into each format risks someone accidentally saving before validation. Template Method keeps the order in one place and leaves selected steps to subclasses.

![export() -> create() -> render(). Choose document. Produce text](../../images/17-template-method-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static abstract class Exporter {
    abstract Document create();
    final String export() { return "export:" + create().render(); }
}
```

1. This demonstration uses an export pipeline.
2. `final export()` fixes the order.
3. First it asks the subclass to `create()` a document.
4. Then it renders the document and builds the result.
5. Focus here on the order of the workflow.
6. The creation step itself also illustrates Factory Method.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Implement imports for CSV and line-based text using read, validate, and save in that order. Record the steps for a valid input. With invalid data, record read and validate only and verify that no data is saved.

[Sources](../../SOURCES.md)
