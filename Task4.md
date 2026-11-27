# Task 4 — Justification of the proposed design

```mermaid
classDiagram
    direction TB

    class CarApplication {
        +main(String[] args)$ void
    }

    class CarController {
        -CarSimulation simulation
        +gas(int amount) void
        +brake(int amount) void
        +turnLeft() void
        +turnRight() void
        +startAllCars() void
        +stopAllCars() void
        +turboOn() void
        +turboOff() void
    }

    class CarSimulation {
        -List~Car~ cars
        -Map carWidths
        -Map carHeights
        -int width
        -int height
        +addCar(Car car, int width, int height) void
        +removeCar(Car car) void
        +getCars() List~Car~
        +setBounds(int width, int height) void
        +update() void
        -handleCollisions() void
    }

    class SimulationTimer {
        -Timer timer
        -CarSimulation simulation
        -CarView view
        -int delay
        +start() void
        +stop() void
        -tick() void
    }

    class CarView {
        -DrawPanel drawPanel
        -CarController controller
        -JButton gasButton
        -JButton brakeButton
        -JButton turboOnButton
        -JButton turboOffButton
        -initComponents() void
        +addCar(Car car, BufferedImage image) void
        +removeCar(Car car) void
        +updateView() void
        +getSimulationWidth() int
        +getSimulationHeight() int
    }

    class DrawPanel {
        -Map carImages
        +addCar(Car car, BufferedImage image) void
        +removeCar(Car car) void
        #paintComponent(Graphics g) void
    }

    class CarImageLoader {
        +loadImage(String path) BufferedImage
    }

    class Car {
        <<abstract>>
        -double x
        -double y
        -double currentSpeed
        -double enginePower
        -String direction
        +getX() double
        +getY() double
        +getCurrentSpeed() double
        +setPosition(double x, double y) void
        +gas(double amount) void
        +brake(double amount) void
        +startEngine() void
        +stopEngine() void
        +move() void
        +turnLeft() void
        +turnRight() void
        +speedFactor()* double
    }

    class Volvo240 {
        +speedFactor() double
    }

    class Saab95 {
        -boolean turboOn
        +setTurboOn() void
        +setTurboOff() void
        +speedFactor() double
    }

    class Movable {
        <<interface>>
        +move() void
        +turnLeft() void
        +turnRight() void
    }

    class TurboCapable {
        <<interface>>
        +setTurboOn() void
        +setTurboOff() void
    }

    CarApplication ..> CarController
    CarApplication ..> CarSimulation
    CarApplication ..> SimulationTimer
    CarApplication ..> CarView
    CarApplication ..> CarImageLoader
    CarApplication ..> Volvo240
    CarApplication ..> Saab95

    CarController --> "1" CarSimulation
    CarController ..> TurboCapable
    CarController ..> Car

    SimulationTimer --> "1" CarSimulation
    SimulationTimer --> "1" CarView

    CarView --> "1" CarController
    CarView *-- "1" DrawPanel

    CarSimulation --> "0..*" Car
    DrawPanel --> "0..*" Car

    Car ..|> Movable
    Volvo240 --|> Car
    Saab95 --|> Car
    Saab95 ..|> TurboCapable
```

## 1. Separation of responsibilities

- The original CarController handles user commands, timing, movement, collisions and graphical updates.
- CarSimulation takes responsibility for movement, car management and collisions.
- SimulationTimer takes responsibility for timing and coordinating updates.
- CarController focuses on user commands.

Principles: SRP, SoC, High Cohesion.

Main benefit: Changing collision behaviour or simulation timing does not require modifying the controller.
## 2. Reducing coupling

- Originally, CarController and CarView depended on each other.
- In the proposed design, SimulationTimer handles graphical updates.
- Therefore, CarController no longer needs a reference to CarView.
- CarSimulation receives numerical boundary and collision dimensions rather than accessing graphical components.
  
Principles: Low Coupling, SoC.

Main benefit: The controller and simulation can operate independently of the graphical interface.
## 3. Introducing the TurboCapable interface

- Originally, CarController depended directly on Saab95 to activate turbo functionality.
- The proposed TurboCapable interface defines setTurboOn() and setTurboOff().
- Any car supporting turbo functionality can implement this interface.
- Cars without turbo functionality do not need to implement it.

Principles: DIP, OCP, ISP.

Main benefit: New turbo-capable car models can be introduced without modifying the controller's turbo logic.
## 4. Generalising image loading

- Originally, DrawPanel explicitly loaded images for Volvo240 and Saab95.
- The proposed CarImageLoader loads images based on a supplied path.
- CarApplication associates cars with their images during initialisation.
- DrawPanel focuses exclusively on storing the car-image associations and drawing the cars.
  
Principles: OCP, SRP, SoC.

Main benefit: New car models can be introduced without modifying the drawing or image-loading classes.
## 5. Improving encapsulation

- The original implementation directly accesses attributes belonging to other objects.
- The proposed design makes internal attributes private and provides public methods for controlled access.
- CarSimulation manages its car collection through addCar(), removeCar() and getCars().
- CarView exposes methods such as updateView() instead of exposing its internal DrawPanel.
- getCars() returns an unmodifiable list.
  
Principles: Encapsulation, Law of Demeter, Low Coupling.

Main benefit: Classes are less dependent on each other's internal implementation details.
## 6. Depending on abstractions

- The car collection is declared as List `<Car>` rather than ArrayList `<Car>`.
- Classes that use the collection do not need to know its specific implementation.
  
Principle: DIP (programming towards abstractions).

Main benefit: The underlying collection implementation can be changed without affecting its users, provided the same interface contract is preserved.
## 7. Conclusion
   The proposed design aims to make the application:
- Easier to maintain.
- Easier to extend.
- Easier to test.
- More reusable.
- More cohesive and less coupled.

Although it introduces additional classes and interfaces, it improves the separation of responsibilities and reduces unnecessary dependencies.