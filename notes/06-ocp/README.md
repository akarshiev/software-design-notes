# 06. Open/Closed Principle

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/06-ocp/README.md)

## Problem and design

When each new discount requires editing the checkout, a change for one customer can break another customer's bill. Make the parts that vary, such as discount calculation, replaceable. Start with a concrete reason to expect variation, since every extra extension point has a maintenance cost.

![100 -> Pricing -> 90. Apply student rule. Return total](../../images/06-ocp-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
interface Pricing { int total(int minorUnits); }
```

1. `Pricing.total` accepts an amount in small currency units and returns the amount to charge.
2. The runnable example passes `n -> n - n / 10`.
3. For 100, division gives 10 and subtraction gives 90.
4. A different rule can implement the same interface while `Checkout.pay` follows its existing steps.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

For a 100-unit order, return 100 for regular customers, 90 for students, and 85 for partners. Add a 5 percent campaign policy and obtain 95 by registering or supplying a new policy. Show the original calculation code does not need editing.

[Sources](../../SOURCES.md)
