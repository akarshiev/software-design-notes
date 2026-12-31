# Code smells and refactoring exercises

A code smell is a reason to inspect a design. For each case, capture the current behavior, improve the internal design, and repeat the original checks. Choose any language and describe what you noticed and what changed in two sentences.

## 1. Duplicate Code

Two delivery methods calculate the same insurance fee. Use one rule and verify that a fee change affects both correctly.

## 2. Long Method

One method validates, totals, and renders an order. Extract steps and verify an invalid order stops before rendering.

## 3. Large Class

An account class changes passwords, formats profiles, and sends alerts. Move alert delivery out and show profile output stays the same.

## 4. Divergent Change

The same report module changes for tax rules and export layout. Put those rules in separate places. Show that changing column order does not affect tax.

## 5. Shotgun Surgery

A currency symbol change currently edits the list, receipt, and email. Route all three through one formatting rule and change the symbol once.

## 6. Long Parameter List

Shipping takes street, city, region, postal code, and country separately. Give them an address type. Verify the formatted destination is identical.

## 7. Feature Envy

An invoice reads a subscription start and end date repeatedly to check eligibility. Move that rule to the subscription and check both endpoints.

## 8. Data Class

Any caller can set a wallet balance. Put deposit and withdrawal rules in the wallet and reject an overdraft without changing the balance.

## 9. Data Clumps

Several APIs pass latitude and longitude together. Introduce a coordinate type and verify that an existing location still plots at the same point.

## 10. Primitive Obsession

Money is stored as an integer and callers can add amounts in different currencies. Introduce money with a currency and reject mixed-currency addition.

## 11. Repeated Switch

Pricing and labels repeat the same customer-tier cases. Give each tier one definition and add a tier with one registration step.

## 12. Speculative Generality

A one-format export ships with three unused hooks. Remove them after checking callers and verify the current export byte for byte.

## Three open practice problems

- **Grade School.** Model a school roster. After solving the specification, add two students in reverse alphabetical order and check the order returned for their grade. Which object owns the sorting rule? [Exercism problem and test cases](https://github.com/exercism/problem-specifications/tree/main/exercises/grade-school)
- **Robot Simulator.** Treat position and bearing as the robot's state. Compare a table of transitions with separate command objects. As an extra check, turn right four times and verify both the starting position and bearing. [Exercism problem and test cases](https://github.com/exercism/problem-specifications/tree/main/exercises/robot-simulator)
- **Book Store.** Calculate the lowest total across valid discount bundles. Separate bundle selection from the pricing policy. Compare two groupings when five different titles and three duplicates can form bundles of sizes 5+3 or 4+4. [Exercism problem and test cases](https://github.com/exercism/problem-specifications/tree/main/exercises/book-store)
