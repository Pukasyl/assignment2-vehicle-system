# Assignment 2: Vehicle Management System

**Course topic:** Object-Oriented Programming — Inheritance and Abstraction
**Author:** _<your name, group>_

## A. Project Overview

### Purpose
The Vehicle Management System is a small Java console application that models different kinds of vehicles (car, motorcycle, truck, electric car) and the drivers who operate them. Its goal is to practise the core OOP ideas of inheritance, abstraction, composition/aggregation and polymorphism on a simple, realistic domain.

### How the OOP concepts are used

| Concept | Where it is used |
|---|---|
| **Abstraction** | `Vehicle` is an `abstract` class. It declares `startEngine()` and `stopEngine()` without a body, so every vehicle must define its own engine behaviour, and it provides the shared `displayInfo()`. |
| **Inheritance** | `Car`, `Motorcycle` and `Truck` extend `Vehicle` and reuse its fields and methods. `ElectricCar extends Car` adds a second level (bonus). |
| **Constructor chaining** | Every subclass constructor starts with `super(brand, year)`. `ElectricCar` calls `Car`'s constructor, which in turn calls `Vehicle`'s. |
| **Method overriding** | `startEngine()`, `stopEngine()` (and `displayInfo()` through `super.displayInfo()`) are overridden in each subclass. |
| **Association** | Each `Vehicle` holds a reference to a `Driver`. One `Driver` object can be shared by many vehicles (**aggregation**), because the driver exists independently of any vehicle. A missing driver is handled safely (see "Null handling" below). |
| **Polymorphism** | `Main` stores all objects in a `Vehicle[]` array and calls the same methods in a loop; the right overridden version runs for each element. |

> **Note on composition vs aggregation.** In strict UML, composition means the part cannot exist without its owner and belongs to exactly one owner. Because one `Driver` is shared by several vehicles here, the relationship is technically **aggregation**. The "has-a Driver" field inside `Vehicle` is the composition-style part of the requirement; the sharing of a single `Driver` object between vehicles is the aggregation part.

## B. Class Hierarchy

```
Vehicle (abstract)
├── Car
│   └── ElectricCar        (bonus: multi-level inheritance)
├── Motorcycle
└── Truck

Driver  (associated with Vehicle)
```

UML diagram: ![UML diagram](docs/uml-diagram.png)

### Superclass and subclasses

* **`Vehicle`** (abstract superclass): fields `brand`, `year`, `driver`; abstract methods `startEngine()`, `stopEngine()`; concrete methods `displayInfo()`, `setDriver()`, `getDriver()`, `displayDriver()`.
* **`Car`**: adds `doors`, `fuelType`.
* **`Motorcycle`**: adds `hasSidecar`.
* **`Truck`**: adds `capacity`, `numAxles`.
* **`ElectricCar`** (bonus): extends `Car`, adds `batteryKwh`. It is a *direct* subclass of `Car` and an *indirect* subclass of `Vehicle`.
* **`Driver`**: fields `name`, `licenseNumber`; method `displayDriverInfo()`.

### Overridden methods

| Method | Car | Motorcycle | Truck | ElectricCar |
|---|---|---|---|---|
| `startEngine()` | key start, mentions fuel type | starter, engine roars | releases air brakes, diesel starts | silent electric start |
| `stopEngine()` | engine off | engine cut off | parking brake, stop | motor off, regenerative braking idle |
| `displayInfo()` | `super` + doors, fuel | `super` + sidecar | `super` + capacity, axles | `super` (Car) + battery |

### Access modifiers

| Modifier | Where | Why |
|---|---|---|
| `private` | `driver` in `Vehicle`; all extra fields of subclasses; fields of `Driver` | Encapsulation: data can only be changed through the class's own methods. |
| `protected` | `brand`, `year` in `Vehicle` | Subclasses (even two levels down, like `ElectricCar`) can use them directly in their messages without getters. |
| default (no modifier) | `displayDriver()` in `Vehicle` | Visible only inside the same package (`Main`, `VehicleTests`), not to outside code. |
| `public` | constructors, getters/setters, overridden methods | The public API of the classes. |

Null handling: a `null` brand becomes `"Unknown"`, a `null` fuel type becomes `"Unknown"`, and `displayDriver()` prints "no driver assigned" instead of throwing a `NullPointerException`.

## C. Instructions to Compile and Run

Requirements: JDK 11 or newer.

```bash
cd src
javac *.java
java Main            # run the demo program
java VehicleTests    # run the self-made tests
```

## D. Screenshots

**Program output (`java Main`)**

![Main output](docs/screenshots/main-output.png)

**Tests (`java VehicleTests`)**

![Test output](docs/screenshots/tests-output.png)

## Testing

`VehicleTests.java` is a small dependency-free test program. It checks that:

* each subclass is created correctly and `super(brand, year)` initialised the inherited fields;
* `ElectricCar` is both a `Car` and a `Vehicle` (indirect inheritance);
* overridden methods run without errors for every element of the `Vehicle[]` array, and the array holds different vehicle types;
* a `Driver` is stored in a vehicle, and one `Driver` can be shared by several vehicles;
* `null` values are handled safely.

Result: **13 passed, 0 failed.**

## E. Reflection

Inheritance made the design much simpler: the fields and methods that every vehicle shares (`brand`, `year`, `displayInfo()`, driver handling) are written once in `Vehicle`, and the subclasses only add what is specific to them. Adding a new type, such as `ElectricCar`, took a few lines because most of the work was already inherited, and the abstract class guarantees that no vehicle can be created without defining how its engine starts and stops. Method overriding let the same call in the loop (`v.startEngine()`) behave differently for a car, a motorcycle and a truck, so `Main` never needs `if`/`instanceof` checks to decide what to do.

The trickiest part was choosing access levels. Making `brand` and `year` `protected` is convenient, because subclasses can use them directly, but it also lets every subclass and every class in the same package change them, which weakens encapsulation; `private` fields with getters are safer. Package-private (default) access is easy to apply by accident, since forgetting a modifier silently restricts the method to the package, and I had to remember that overriding a method cannot reduce its visibility. I also had to be careful with the difference between composition and aggregation: since one driver is shared by several vehicles, the relationship is really aggregation, and null checks were needed so that a vehicle without a driver does not crash the program.

## Repository Structure

```
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── ElectricCar.java      (bonus)
│   ├── Driver.java
│   ├── Main.java
│   └── VehicleTests.java
├── docs/
│   ├── screenshots/
│   └── uml-diagram.png
├── README.md
└── .gitignore
```
