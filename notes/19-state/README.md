# 19. State

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/19-state/README.md)

## Problem and design

An order can be paid when it is new, but charging an already paid order can cause a duplicate payment. Write down which events each state accepts and what state follows. A small state machine can store these rules in an enum. When behavior grows across many operations, separate state objects can hold it.

![NEW -> PAID. pay()](../../images/19-state-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
enum OrderState {
    NEW, PAID, SHIPPED;
    OrderState pay() {
        if (this != NEW) throw new IllegalStateException();
        return PAID;
    }
}
```

1. Call `OrderState.NEW.pay()`.
2. The check accepts `NEW` and returns `PAID`.
3. Save that returned value as the current state.
4. Calling `pay()` on `PAID` throws before any change.
5. The snippet models one transition and performs no financial transaction.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Model new, paid, shipped, and cancelled orders. Verify new -> paid -> shipped. A second pay on a paid order must not record a second charge. Reject cancellation after shipping and confirm the order stays shipped.

## Worked problem: two clicks on Pay

Order 27 accepts payment in NEW, shipment in PAID and cancellation in NEW. SHIPPED and CANCELLED are terminal in this exercise. Draw the legal transitions first. Then choose how a caller observes rejection.

![Permitted transitions for order 27](../../images/excalidraw/order-state.png)

| Trace | Expected result |
|---|---|
| pay, pay | First payment moves to PAID. Reject the second with no new payment. |
| pay, ship, cancel | Finish in SHIPPED. Reject cancellation. |
| cancel, pay | Remain in CANCELLED. No charge is attempted. |

The state diagram specifies behavior. Use a small enum and a transition table while the actions stay simple. When each transition starts owning different dependencies or substantial logic, give the states their own implementations and run the same traces. Persist an idempotent payment reference when integrating a real provider.

[Editable Excalidraw drawing](../../images/excalidraw/order-state.excalidraw) · Reading: *Design Patterns*, pp. 50-51.

[Sources](../../SOURCES.md)
