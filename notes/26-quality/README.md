# 26. Quality attributes and ATAM

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/26-quality/README.md)

## Problem and design

“Fast” gives a team little guidance. A measurable scenario describes the trigger, the operating conditions, the affected part, the expected response, and how to measure it. ATAM is an architecture evaluation method that uses scenarios to uncover risks and trade-offs. For example, caching may reduce response time while making fresh data harder to guarantee.

![100 users -> Booking API -> p95 <= 200 ms. Concurrent requests. Target](../../images/26-quality-en.png)

## Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
record LatencyScenario(int concurrentUsers, int p95Millis) {}
```

1. `LatencyScenario(100, 200)` records a target of 200 ms for the 95th percentile with 100 concurrent users.
2. This percentile describes the time within which about 95 percent of requests finish.
3. Run a load test, collect response times, and compare the measured percentile with the target.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Compare direct database reads with cached reads for booking availability. Set a load and a p95 target, plus a maximum tolerated age for cached data. Add a database-outage scenario. Explain the likely failure of each design and how you would measure both results.

## Worked problem: a seat is confirmed but mail is down

Suppose two students request the last seat in course 27. The mail service then goes offline for ten minutes. Split the requirement into a correctness rule and a measurable recovery goal. The numbers below are exercise targets.

| Part of a quality scenario | Enrollment example |
|---|---|
| Source and stimulus | Two students submit requests while the mail provider stops responding. |
| Environment and artifact | Admissions are open. The enrollment service and its database are running. |
| Response and measure | Confirm one seat. For a backlog of 27 notices and no new arrivals, deliver all within 60 seconds of mail recovery. |

![The transaction commits the seat and outbox event together. The relay delivers later.](../../images/excalidraw/enrollment-outbox.png)

**Decision.** Commit the seat and an outbox row in one database transaction. A relay retries delivery using the event ID. If sending succeeds but recording success fails, a second attempt is possible. The downstream sender must support deduplication for a one-message guarantee. The delay trades prompt mail for a shorter booking transaction. Measure both confirmation latency and the age of the oldest unsent notification.

**Test the boundary.** Two simultaneous enrollments must produce one winner. A retry by that student must consume zero extra seats. Cancellation releases exactly one seat. The Java lab exercises these rules in one process. A multi-instance deployment also needs a shared atomic capacity check and a uniqueness rule for active registrations.

[Java lab](../../examples/EnrollmentLab.java) · [Editable Excalidraw drawing](../../images/excalidraw/enrollment-outbox.excalidraw) · Reading: *Software Architecture*, pp. 62-71 (quality scenarios and ATAM).

[Sources](../../SOURCES.md)
