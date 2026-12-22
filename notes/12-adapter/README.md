# 12. Adapter

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/12-adapter/README.md)

## Problem and design

A dashboard displays Celsius, but an old sensor reports Fahrenheit. Passing its number straight to the dashboard would display freezing water as 32 degrees Celsius. Place the conversion at the boundary so the dashboard can keep asking for Celsius.

![Celsius.read() -> SensorAdapter -> LegacySensor. Call target interface. Read Fahrenheit](../../images/12-adapter-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
record SensorAdapter(LegacySensor sensor) implements Celsius {
    public double read() { return (sensor.fahrenheit() - 32) * 5 / 9; }
}
```

1. The client calls `read()` through `Celsius`.
2. `SensorAdapter` reads the old Fahrenheit value, subtracts 32, and multiplies by 5/9.
3. With 212, the result is 100.
4. For a sensor that can fail, design the adapter to report the failure according to the new contract.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Adapt a Fahrenheit reader. Check 32 F -> 0 C, 212 F -> 100 C, and -40 F -> -40 C. Simulate unavailable input and surface an explicit error.

[Sources](../../SOURCES.md)
