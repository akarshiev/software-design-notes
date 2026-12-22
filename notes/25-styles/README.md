# 25. Architectural styles

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/25-styles/README.md)

## Problem and design

An import program may read a row, trim spaces, check fields, and save valid rows. Pipes and filters represent this as a series of transformations. A layered design instead groups responsibilities such as input, application policy, and persistence. Layers are code boundaries. Tiers describe where those parts are deployed.
Other styles organize work differently. A repository style gives components a shared data store. An event-based style publishes facts such as `EnrollmentAccepted` for interested consumers. An interpreter runs rules expressed in an input language. A feedback control system compares a measurement with a target and adjusts its output.

![Raw row -> Clean -> Validate -> Save. Read. Trim. Accept valid row](../../images/25-styles-en.png)

## Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
interface Filter { String apply(String input); }
```

1. `Filter.apply` receives one string and returns its transformation.
2. For example, a trim filter turns `  Ada  ` into `Ada`.
3. A downstream validator receives that result.
4. The tiny interface models the shape of a stage.
5. The complete pipeline also needs a decision for rejected rows and write failures.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Sketch layered and filter designs for importing `  Ada  `, a blank row, and `Ali`. Implement one design. Verify two saved rows and one rejected row. Explain what happens on retry after a failed save, and compare how each design would add a new validation rule.

[Sources](../../SOURCES.md)
