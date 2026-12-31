# 23. Model-View-Controller

[Contents](../../README.md) | [O'zbekcha](../../uz/notes/23-mvc/README.md)

## Problem and design

A task list might be displayed as a web page and as terminal output. If the rules for task names live inside one screen, the other screen has to repeat them. Keep the data and rules in the model, display in the view, and input handling in the controller.

![User -> Controller -> View. Open course. Pass course to view](../../images/23-mvc-en.png)

## Java example

This Java sketch expresses the design idea. Use the diagram and exercise to explore the rest of the system.

```java
record Course(String title) {}
interface CourseView { void show(Course course); }
record CourseController(CourseView view) {
    void open(Course course) { view.show(course); }
}
```

1. The sketch stores a title in `Course`.
2. The controller's `open(course)` receives a request to display it and calls `view.show(course)`.
3. Supply a different view to change the output.
4. A fuller model would validate its title and expose domain operations independently of the view.

## Practice task

Choose any programming language. Demonstrate the requested cases in your program or in the diagrams where the task asks for design work.

Build a model that adds and completes tasks. Reject a name containing only spaces. Verify add and complete without opening a UI. Then display the same completed task through a console view and a second text format.

## Trace one click

![Model, view and controller relationships](../../images/commons/ModelViewControllerDiagram.svg)

A student clicks Enroll. The controller parses the course ID and calls the enrollment operation. The model decides whether a seat remains. The view displays the result, including the sold-out case. To check the boundary, replace the browser view with a console view. Both must get the same decision for course 27.

Image: Gfbares, SVG tracing by Stannered, public domain. [Original on Wikimedia Commons](https://commons.wikimedia.org/wiki/File:ModelViewControllerDiagram.svg)

[Sources](../../SOURCES.md)
