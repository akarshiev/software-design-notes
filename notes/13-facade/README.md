# 13. Facade

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/13-facade/README.md)

## Problem and design

A caller may need to run an export and then save an audit entry. If every caller repeats both calls, one can forget the audit. A facade offers one operation around the usual sequence. The underlying services remain separate and can have their own failure rules.

![Caller -> ExportFacade -> Exporter, Audit. Run one operation. Export. Record length](../../images/13-facade-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record ExportFacade(Exporter exporter, ReceiptStore audit) {
    String run() { String result = exporter.export(); audit.save(result.length()); return result; }
}
```

1. `ExportFacade.run()` gets the export result, records its length, and returns the result.
2. For `export:text`, the audit records 11.
3. If export throws, the next line has no result to record.
4. A real workflow must also decide what to do if the audit step fails after exporting.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Provide one travel booking operation that reserves transport and lodging and sends a notice on success. Verify all three calls on success. If lodging fails after transport is reserved, cancel transport and verify no success notice is sent.

[Sources](../../SOURCES.md)
