# 27. Product lines and architecture decisions

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/27-product-lines/README.md)

## Problem and design

A school and university may share enrollment, yet only the university offers semesters and scholarships. Copying the entire application makes fixes expensive across variants. A product line identifies shared capabilities and which options vary. An architecture decision record (ADR) explains a decision, the alternatives, and its consequences.

![Shared enrollment -> School, University. Core options. Adds semesters](../../images/27-product-lines-en.png)

## Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
record Features(boolean scholarships, boolean semesters) {}
```

1. `Features` records whether scholarships and semesters are on.
2. `new Features(false, false)` can describe school and `new Features(true, true)` university.
3. If scholarships require semesters under the product rules, add validation at the configuration boundary.
4. The record here only stores the flags.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Create a feature table for school and university with two shared and two varying capabilities. Accept both valid variants and reject scholarships without semesters. Write one ADR comparing a shared implementation with two separate applications.

[Sources](../../SOURCES.md)
