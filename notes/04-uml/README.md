# 04. UML and checking a model

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/04-uml/README.md)

## Problem and design

A booking application has several kinds of questions. Which data belongs to a booking? What happens when a user confirms one? Can a cancelled booking be confirmed? A class diagram answers the first question, a sequence diagram shows messages in order, and a state diagram shows permitted changes over a booking's lifetime.
For a tiny state model, list every reachable state and check each possible action in that state. In a larger model, model checking can automate that exploration. A state name alone does not specify an allowed transition.

![NEW -> CONFIRMED -> CANCELLED. Confirm. Cancel](../../images/04-uml-en.png)

## Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
enum Booking { NEW, CONFIRMED, CANCELLED }
```

1. `Booking` names three states.
2. An `enum` restricts the field to these names.
3. A separate transition rule must still decide when each action is valid.
4. Follow every arrow from `CANCELLED`.
5. If any path leads back to `CONFIRMED` against the requirements, the model has a problem.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Draw class, sequence, and state diagrams for holding, confirming, and cancelling one seat. Show a successful confirmation and a rejected confirmation after cancellation. Document which operation must be atomic when two people try to claim the last seat.

[Sources](../../SOURCES.md)
