# 24. Architecture and the 4+1 views

[Home](../../README.md) | [Uzbek](../../uz/notes/24-views/README.md)

## Notes

- Logical views describe domain structure; process views describe runtime concurrency.
- Development views describe code organization; physical views describe deployment.
- Scenarios connect the views.

## Java example

```java
interface EnrollmentPort { void enroll(String student, String course); }```

See the [runnable examples](../../examples/DesignExamples.java) for supporting types. Architecture snippets illustrate a boundary, not a complete system.

## Practice task

Describe course enrollment through all 4+1 views. Add a deployment diagram and distinguish processes from machines.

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
