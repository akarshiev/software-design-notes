# Software Design Notes

English notes on OOD, SOLID, design patterns, and software architecture.

[English](README.md) | [Uzbek](uz/README.md)

## Getting started

- Understand classes, interfaces, exceptions, and collections first.
- Read notes -> run Java examples -> solve the task -> explain your decisions.
- Choose any programming language for tasks. Examples use Java 17+.
- Run: `java examples/DesignExamples.java`.

Each lesson starts with a practical problem. Use the diagram and the numbered Java walkthrough to follow the design. Then work through the exercise in a language of your choice and check the stated results.

## Contents

- [ ] [01. Objects and responsibilities](notes/01-ood/README.md)
- [ ] [02. Abstraction and encapsulation](notes/02-encapsulation/README.md)
- [ ] [03. Coupling, cohesion, and composition](notes/03-coupling/README.md)
- [ ] [04. UML and checking a model](notes/04-uml/README.md)
- [ ] [05. Single Responsibility Principle](notes/05-srp/README.md)
- [ ] [06. Open/Closed Principle](notes/06-ocp/README.md)
- [ ] [07. Liskov Substitution Principle](notes/07-lsp/README.md)
- [ ] [08. Interface Segregation Principle](notes/08-isp/README.md)
- [ ] [09. Dependency Inversion Principle](notes/09-dip/README.md)
- [ ] [10. Singleton](notes/10-singleton/README.md)
- [ ] [11. Factory Method](notes/11-factory-method/README.md)
- [ ] [12. Adapter](notes/12-adapter/README.md)
- [ ] [13. Facade](notes/13-facade/README.md)
- [ ] [14. Composite](notes/14-composite/README.md)
- [ ] [15. Proxy](notes/15-proxy/README.md)
- [ ] [16. Decorator](notes/16-decorator/README.md)
- [ ] [17. Template Method](notes/17-template-method/README.md)
- [ ] [18. Chain of Responsibility](notes/18-chain/README.md)
- [ ] [19. State](notes/19-state/README.md)
- [ ] [20. Command](notes/20-command/README.md)
- [ ] [21. Observer](notes/21-observer/README.md)
- [ ] [22. Strategy and Flyweight](notes/22-strategy/README.md)
- [ ] [23. Model-View-Controller](notes/23-mvc/README.md)
- [ ] [24. Architecture and the 4+1 views](notes/24-views/README.md)
- [ ] [25. Architectural styles](notes/25-styles/README.md)
- [ ] [26. Quality attributes and ATAM](notes/26-quality/README.md)
- [ ] [27. Product lines and architecture decisions](notes/27-product-lines/README.md)

- [Code smells lab](tasks/code-smells.md)
- [Capstone project](tasks/capstone.md)
- [Sources](SOURCES.md)

## Verification

Run from the repository root with JDK 17+:

- `javac --release 17 -d .build examples/*.java`
- `java -cp .build DesignExamples`
- `java -cp .build DesignExamplesChecks`
