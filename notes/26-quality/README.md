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

[Sources](../../SOURCES.md)
