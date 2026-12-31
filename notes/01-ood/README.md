# 01. Objects and responsibilities

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/01-ood/README.md)

## Problem and design

A library can own two copies of one title. If you store a single borrowed flag on the title, lending the first copy makes the second unavailable as well. Give each physical copy its own identity and let a loan record which copy and reader are involved. On a CRC card, write what the copy is responsible for and name the other objects it needs to work with.
Use the copy example to distinguish identity from value. Copy A and copy B stay distinct even if all title details match. Two descriptions of the same title can be compared by their values.

![Caller -> Stock -> Quantity. Calls receive or ship. Maintains](../../images/01-ood-en.png)

## Java example

The excerpt below isolates the part discussed in this lesson. Run the shared examples with `java examples/DesignExamples.java` from the repository root.

```java
static final class Stock {
    private int quantity;
    void receive(int n) {
        if (n <= 0) throw new IllegalArgumentException("positive quantity required");
        quantity = Math.addExact(quantity, n);
    }
    void ship(int n) {
        if (n <= 0 || n > quantity) throw new IllegalArgumentException("invalid shipment");
        quantity -= n;
    }
    int quantity() { return quantity; }
}
```

1. The Java example moves to a small warehouse.
2. `Stock` owns the quantity.
3. `receive(5)` adds five items.
4. `ship(2)` checks availability, then leaves three.
5. Keeping the check with the quantity gives one object responsibility for valid stock.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a loan register with one title and copies A and B. Lend A to one reader and B to another. Reject a second active loan of A. Return A and show that it can be lent again.

## Worked problem: who owns copy 27?

A librarian scans two copies of the same book, 27 and 28. A reader borrows 27. What should the catalog display for 28? Start with a CRC card (Class, Responsibility, Collaborator) for each concept. Walk through the story by handing the request from one card to the next.

| Class | Responsibility | Collaborator |
|---|---|---|
| Title | Describe an edition once | BookCopy |
| BookCopy | Identify one lendable item | Title, Loan |
| Loan | Track the borrower, due date and return for one checkout | BookCopy |

The availability lookup asks whether this copy has an active loan. A second reader can take 28. Returning 27 closes its loan and keeps the history. To test the design, lend both, return 27, then check that 28 still has its original borrower. If two librarians can lend the same copy concurrently, enforce one active loan per copy in the shared store.

![A title can have several copies. A copy has at most one active loan.](../../images/excalidraw/copy-and-loan.png)

[Editable Excalidraw drawing](../../images/excalidraw/copy-and-loan.excalidraw) · Reading: *Object-Oriented Design*, pp. 17-18 (CRC).

[Sources](../../SOURCES.md)
