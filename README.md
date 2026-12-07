# S1.01 - Java Inheritance & Polymorphism

Progressive Java OOP project organized in three levels. It covers encapsulation, inheritance, abstract classes, `static` / `final`, interfaces, runtime polymorphism and layered architecture (domain / business logic / console UI).

## Technologies

- **Language:** Java 17+ (uses `switch` arrow expressions and pattern matching)
- **Build tool:** Apache Maven
- **IDE:** IntelliJ IDEA
- **Version control:** Git & GitHub (Conventional Commits)

## Project Structure

```text
s1-01-inheritance-polymorphism/
├── pom.xml
├── README.md
└── src/main/java/
    ├── level1/
    │   ├── exercise1/   # Instrument, WindInstrument, StringInstrument, PercussionInstrument, Main
    │   └── exercise2/   # Car (static vs final), Main
    ├── level2/
    │   └── exercise1/   # Phone, Camera, Clock, SmartPhone, Main
    └── level3/
        ├── exercise1/   # Sports Newsroom: Editor, News (+5 subclasses), NewsroomManager, Main
        ├── exercise2/   # Tech Repair Center: Technician, RepairOrder (+5 subclasses), ServiceCenterManager, Main
        └── exercise3/   # Fleet & Logistics: Driver, Shipment (+5 subclasses), LogisticsManager, Main
```

## Level 1 - Inheritance and JVM Memory

### Exercise 1 - Musical Instruments

- Abstract class `Instrument` (`name`, `price`, abstract `play()`), with three subclasses overriding `play()`.
- Constructor chaining with `super(...)`; fields are `private` and accessed through getters.
- **Class loading:** the JVM loads a class only once, on the first `new` or the first access to a `static` member.
  - `static { ... }` runs once, when the class is loaded.
  - `{ ... }` (instance block) runs before every constructor call.

### Exercise 2 - Car (`static` vs `final`)

| Attribute | Modifiers      | Scope                      | Mutable?           | Initialised                           |
|:----------|:---------------|:---------------------------|:-------------------|:--------------------------------------|
| `BRAND`   | `static final` | Class (shared constant)    | No                 | At declaration or in a `static` block |
| `model`   | `static`       | Class (shared by all cars) | Yes                | At declaration or via setter          |
| `power`   | `final`        | Instance                   | No (once assigned) | In the constructor                    |

- `Car.brake()` is `static` (no object needed); `accelerate()` is an instance method.
- Changing `model` affects every `Car`; `power` stays independent per object.

## Level 2 - Inheritance vs. Interfaces

### Exercise 1 - SmartPhone

- `SmartPhone extends Phone implements Camera, Clock`.
- **IS-A** (inheritance) defines identity; **CAN-DO** (interfaces) defines capabilities.
- Interface-typed references (`Clock clock = new SmartPhone(...)`) only expose that contract, enabling loose coupling and heterogeneous collections such as `List<Camera>`.

## Level 3 - Layered Architecture with Polymorphism

Both exercises share the same design:

```text
Main (console UI)  ->  Manager (business logic)  ->  Owner entity (List of items)  ->  Abstract item + 5 subclasses
```

- **Main:** menu, `Scanner` input, validation of empty fields, output messages. Reads input with `nextLine().trim()` and parses numbers inside `readInt` (`try-catch`).
- **Manager:** no `Scanner` and no `System.out`. Returns `boolean`, `List`, `int` or `double`; `null` / `-1` mean "not found".
- **Domain:** abstract base class with two abstract calculation methods; each subclass calls `setX(calculateX())` at the end of its constructor, after assigning its own attributes.

### Exercise 1 - Sports Newsroom (`level3.exercise1`)

Classes: `Editor`, abstract `News`, `FootballNews`, `BasketballNews`, `TennisNews`, `F1News`, `MotorcyclingNews`, `NewsroomManager`, `Main`.

- `Editor`: `name`, immutable `dni`, shared `static` `salary = 1500.0`, and a `List<News>`.
- `News`: `headline`, `text` (starts as `""`), `score`, `price`, with abstract `calculatePrice()` and `calculateScore()`.

| Subclass     | Base price | Price modifiers                                                     | Base score | Score modifiers                                                         |
|:-------------|:-----------|:--------------------------------------------------------------------|:-----------|:------------------------------------------------------------------------|
| Football     | 300 €      | +100 Champions League; +100 Barça/Madrid; +50 Ferran Torres/Benzema | 5          | +3 Champions League; +2 Liga; +1 Barça/Madrid; +1 Ferran Torres/Benzema |
| Basketball   | 250 €      | +75 Euroleague; +75 Barça/Madrid                                    | 4          | +3 Euroleague; +2 ACB; +1 Barça/Madrid                                  |
| Tennis       | 150 €      | +100 Federer/Nadal/Djokovic                                         | 4          | +3 Federer/Nadal/Djokovic                                               |
| F1           | 100 €      | +50 Ferrari/Mercedes                                                | 4          | +2 Ferrari/Mercedes                                                     |
| Motorcycling | 100 €      | +50 Honda/Yamaha                                                    | 3          | +3 Honda/Yamaha                                                         |

Menu: 1 Introduce editor, 2 Remove editor, 3 Assign news to an editor, 4 Remove news, 5 Show all news by editor, 6 Calculate news score, 7 Calculate news price, 0 Exit.

### Exercise 2 - Tech Repair Center (`level3.exercise2`)

Classes: `Technician`, abstract `RepairOrder`, `SmartphoneRepair`, `LaptopRepair`, `ConsoleRepair`, `SmartwatchRepair`, `TabletRepair`, `ServiceCenterManager`, `Main`.

- `Technician`: `name`, immutable `employeeId`, shared `static` `baseSalary = 1650.0`, and a `List<RepairOrder>`.
- `RepairOrder`: `ticketCode`, `issueDescription` (starts as `""`), `warrantyMonths`, `totalCost`, with abstract `calculateTotalCost()` and `calculateWarrantyMonths()`.
- Attributes that feed the calculations (`brand`, `component`...) have no setters, so cost and warranty cannot become stale.

| Subclass | Base cost | Cost modifiers | Base warranty | Warranty modifiers |
| :-- | :-- | :-- | :-- | :-- |
| Smartphone | 80 € | +50 Apple/Samsung; +70 Screen/Motherboard | 6 months | +6 Apple/Samsung; +3 Battery |
| Laptop | 120 € | +80 MacBook/ThinkPad; +90 Motherboard/GPU | 6 months | +6 MacBook/ThinkPad; +6 Motherboard |
| Console | 90 € | +45 PS5/Xbox Series X; +40 HDMI | 3 months | +3 PS5/Nintendo Switch; +3 HDMI |
| Smartwatch | 60 € | +35 Apple Watch/Garmin | 3 months | +3 Apple Watch/Garmin |
| Tablet | 85 € | +45 iPad/Galaxy Tab; +60 Screen | 6 months | +6 iPad/Galaxy Tab |

`ServiceCenterManager`:

- Public methods: `addTechnician`, `removeTechnician`, `assignOrderToTechnician`, `removeOrderFromTechnician`, `getOrdersByTechnician`, `calculateOrderWarranty`, `calculateOrderCost`, plus the helper `hasTechnician`.
- `getOrdersByTechnician` returns `null` if the technician does not exist, and an empty list if they have no orders.
- Ticket codes are unique across all technicians.
- All inputs are normalized with `trim()` and compared with `equalsIgnoreCase(...)` (single `isBlank` helper).

Menu: 1 Register technician, 2 Remove technician, 3 Assign repair order, 4 Remove repair order, 5 Show orders by technician, 6 Calculate warranty (months), 7 Calculate total cost (€), 0 Exit.

Example: Apple smartphone with a `Screen` repair costs 200 € (80 + 50 + 70) and has 12 months of warranty (6 + 6).

### Exercise 3 - Fleet & Logistics (`level3.exercise3`)

Classes: `Driver`, abstract `Shipment`, `StandardParcel`, `ExpressEnvelope`, `RefrigeratedCargo`, `HeavyPallet`, `VehicleTransport`, `LogisticsManager`, `Main`.

- `Driver` owns its assigned shipments and exposes a read-only list.
- `LogisticsManager` registers drivers, assigns shipments with fleet-wide unique tracking codes, and calculates cost or delivery days by driver license and tracking code.
- Shipment cost and delivery estimates are calculated by each shipment subtype.

Menu: 1 Register driver, 2 Remove driver, 3 Assign shipment, 4 Remove shipment, 5 Show shipments by driver, 6 Calculate estimated delivery, 7 Calculate total cost, 0 Exit.

## Running the Project

```bash
# Compile
javac -d out $(find src/main/java -name "*.java")

# Run any exercise
java -cp out level3.exercise1.Main
java -cp out level3.exercise2.Main
java -cp out level3.exercise3.Main
```

Or open the project in IntelliJ IDEA as a Maven project and run the `Main` class of the desired package.

## Engineering Conventions

- All code, identifiers, UI messages and commits are written in English.
- Conventional Commits (`feat:`, `fix:`, `docs:`, `refactor:`), with atomic commits per layer.
- Principles applied: KISS, DRY, Single Responsibility, early return (guard clauses), no magic behaviour hidden in the UI layer.
