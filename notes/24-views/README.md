# 24. Architecture and the 4+1 views

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/24-views/README.md)

## Problem and design

A developer needs to find the enrollment rule in the code. An operator needs to know where that code runs. A concurrency review asks what happens when two requests reach it together. The logical, process, development, and physical views address these different concerns. The plus one is a set of scenarios that connect them.

![Enrollment -> Logical, Process, Development, Physical. Domain. Runtime. Code. Deployment](../../images/24-views-en.png)

## Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
interface EnrollmentPort { void enroll(String student, String course); }
```

1. `EnrollmentPort.enroll` marks an application boundary.
2. Logically it accepts a student and course.
3. In development, place its implementation in an enrollment module.
4. At runtime, two requests can call it concurrently.
5. Physically, its implementation might run in an API process that talks to a database on another host.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Draw a panel for each view for enrollment. Trace one successful request and two requests for the last seat. Label the owning module, concurrent processes or threads, and deployment nodes. Explain where the seat limit is enforced.

[Sources](../../SOURCES.md)
