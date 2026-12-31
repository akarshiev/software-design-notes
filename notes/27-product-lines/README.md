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

## Worked problem: two editions, one enrollment rule

A campus sells standard and sponsored editions. Both enforce the same seat limit. Only pricing and the receipt footer vary. Make an explicit configuration with a pricing policy and a footer formatter. Keep capacity checks in the shared enrollment module. Write an architecture decision record (ADR) with context, decision, alternatives and consequences.

**Acceptance check.** For a price of 27 units the standard edition charges 27 and a full scholarship charges 0. Both must reject the second claim on an occupied seat. An unsupported policy name must fail at startup. If a later edition introduces a waiting list, revisit the shared enrollment contract before adding another configuration switch.

Reading: *Software Architecture*, pp. 73-77 (product lines and reference architecture).

[Sources](../../SOURCES.md)
