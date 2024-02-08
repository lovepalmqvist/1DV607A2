# Stuff lending system OO-design
This document describes the design according to the requirements presented in assignment 2.

## Architectural Overview
The application uses the model-view-controller (MVC) architectural pattern. The view is passive and gets called from the controller. The view may only read information from the model, not directly change it.

### Class Diagram
![class diagram](img/actual-final-class-diagram-nodoubt.jpeg)

We wanted to use realization instead of generalisation when it comes to our interfaces, but genmymodel wouldn't let us. We did not include relations to enums in our class diagram as we assumed it wasn't neccessary. We also didn't include all operations and method, but the required ones for the object diagram, as the readability is bad enough as it is.

### Sequence Diagram
![sequence diagram](img/sequence-diagram.jpeg)

### Object Diagram
![object diagram](img/object-diagram-2.jpeg)
