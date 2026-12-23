# Vehicle Management System

## A. Project Overview
A Java console application that manages different vehicles and their drivers.

- **Abstraction:** `Vehicle` is abstract and declares `startEngine()` and `stopEngine()`.
- **Inheritance:** `Car`, `Motorcycle`, `Truck` extend `Vehicle`; `ElectricCar` extends `Car`.
- **Composition:** each `Vehicle` creates and owns its `Engine`.
- **Aggregation:** a `Driver` is created outside the vehicle and can be shared by several vehicles.

Note on the task wording: it calls the Vehicle–Driver link composition while also allowing one driver for many vehicles. A shared object with its own lifetime is aggregation in OOP terms, so it is modelled that way, and `Engine` demonstrates true composition.

## B. Class Hierarchy
```
Vehicle (abstract)
├── Car
│   └── ElectricCar
├── Motorcycle
└── Truck
```
- Direct inheritance: `Car`, `Motorcycle`, `Truck` from `Vehicle`.
- Indirect inheritance: `ElectricCar` inherits from `Vehicle` through `Car`.

### Overridden methods
| Class | Methods |
|---|---|
| Car, Motorcycle, Truck | `startEngine()`, `stopEngine()`, `displayInfo()` |
| ElectricCar | `startEngine()`, `displayInfo()` |

Every subclass constructor calls `super(...)`.

### Access modifiers
- `private`: fields used only inside their own class (`brand`, `doors`, `name`).
- `protected`: `year` and `getEngine()`, available to subclasses.
- default (no modifier): the `Engine` class and its members, visible only within the package.
- `public`: the classes and methods that form the program's interface.

![UML diagram](docs/uml-diagram.png)

## C. Compile and Run
Requires JDK 8 or newer.
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/output.png)

## E. Reflection
Inheritance made the project easier. All vehicles have a brand, a year and a driver, so I put them in the Vehicle class and did not repeat the code. Method overriding lets each vehicle start and stop in its own way, but I can still use one array and one loop for all of them.

The difficult part was access modifiers. Private fields can be used only inside their class. Protected members can be used by subclasses and classes in the same package. Default access works only inside the same package, and it is easy to miss because it has no keyword.
