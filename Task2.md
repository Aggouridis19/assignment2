# Task 2: Dependencies

The UML diagram shows the current design of Assignment 2 after Task 1A and Task 1B. It is based on the Java source code in commit `21c8bfa`. The main classes are the car model, the controller and the graphical interface. The `TimerListener` is a private inner class of `CarController`.

## 1. Which dependencies are necessary?

- **Volvo240 and Saab95 -> Car:** Both classes extend `Car` because they share common behaviour, such as movement, gas and brake. Each subclass has its own implementation of `speedFactor()`. This is a useful generalisation that avoids duplicating code.
- **Car -> Movable:** `Car` implements the `Movable` interface. It provides the movement operations that the interface requires.
- **CarController -> Car:** The controller needs to access the cars to send commands to them. Using the abstract class `Car` for most operations is useful because the same loop works for both Volvo and Saab without needing to know their exact types.
- **CarView -> CarController and DrawPanel:** The view needs to communicate the user's button clicks to the controller and display the panel. Some connection between these parts is necessary, although it does not need to be as strong as it is now.
- **DrawPanel -> Car:** The panel needs the car positions in order to draw the cars. The current map stores each car and its image. It uses `getX()` and `getY()` to find the correct drawing position.
- **CarApplication -> other classes:** The application creates the controller, cars and view and connects them when the program starts. Dependencies on concrete classes at this point are reasonable because the application has to choose which objects to create.

The dependencies on Swing, such as `JFrame` and `JPanel`, are also reasonable in the graphical part of the program. The car model itself does not depend on the graphical interface, which is good for reuse.

## 2. Which classes depend on each other even though they should not?

`CarController` has a field of type `CarView`, while `CarView` has a field of type `CarController`. This means that the two classes depend on each other. This mutual dependency increases coupling because it is more difficult to use the controller separately from the window. The view needs to send user commands, but the controller should not need direct access to the view's internal components.

The `TimerListener` inside the controller is also dependent on the graphical interface. It moves the cars, checks for collisions and then repaints the panel. It accesses `frame.drawPanel` to get the dimensions of both the car images and the panel. Collision handling is therefore dependent on the graphical representation of the simulation.

These dependencies could be reduced by separating the simulation logic from the GUI. The simulation can work with car sizes and boundary dimensions without knowing how the cars are drawn. This would make the code easier to test and maintain. The timer could coordinate the simulation and the graphical update, as proposed in Task 4.

## 3. Are there any dependencies that are stronger than necessary?

**ArrayList in CarController:** The field `cars` is declared as `ArrayList<Car>`. The program only needs ordinary list operations, such as adding cars and iterating over them. It could be declared as `List<Car>` while still creating an `ArrayList` object. This follows the Dependency Inversion Principle (DIP) because the rest of the code would depend on the list abstraction rather than its concrete implementation.

**Saab95 in CarController:** In `turboOn()` and `turboOff()`, the controller uses `instanceof Saab95` and casts the car to `Saab95`. This creates a direct dependency on a particular car model. An interface such as `TurboCapable`, containing only the turbo operations, would allow the controller to work with other turbo-capable cars as well. This would reduce coupling and follow DIP.

**GUI details in the timer:** The timer knows that `CarView` contains a `DrawPanel` and that the panel provides car image and window dimensions. The timer should receive only the information needed for collision handling and use a method to request a graphical update. This would make it less dependent on the implementation of the GUI.

## 4. Can you identify any violations of other design principles?

### Open-Closed Principle (OCP)

The normal car commands already make good use of polymorphism because they operate on `Car`. However, the turbo commands are written specifically for `Saab95`. If another turbo-capable car were added directly under `Car`, the controller's turbo methods would need to change. The `TurboCapable` interface proposed in Task 4 would solve this problem.

`DrawPanel` already supports multiple cars through its `Map<Car, BufferedImage>`. However, its constructor still loads the Volvo and Saab images directly. If another model is added using the same image-loading approach, the panel would need to be modified. Loading the images separately and passing them to the panel would make adding new models easier.

### Encapsulation and Law of Demeter (LoD)

Several fields are package-private, such as `cars`, `frame`, `drawPanel`, `volvoImage` and `saabImage`. `CarApplication` accesses these fields directly, for example `cc.frame.drawPanel.addCar(...)`. The timer also accesses `frame.drawPanel` directly. This means that these classes know about the internal structure of other objects, creating stronger dependencies than necessary.

Making the fields private and providing suitable methods, such as adding a car or updating the view, would improve encapsulation and follow the Law of Demeter. Returning an unmodifiable view or copy of the car list would also prevent other classes from changing the collection directly.

### Single Responsibility Principle (SRP) and Separation of Concerns (SoC)

The controller handles user commands, while its inner timer listener also handles movement, collision detection and graphical updates. These are different reasons for the controller module to change. Separating simulation logic, timing and user commands would improve cohesion. Similarly, `DrawPanel` both loads specific images and draws them, so image loading could be separated from rendering.

The car classes have better cohesion because their fields and methods are mainly concerned with the car's behaviour. They do not need to know about the GUI or controller.

## Conclusion

The current design uses a common `Car` abstraction, supports more than one car and separates the basic car behaviour from the GUI. The main design problems are the mutual dependency between the controller and view, direct access to internal fields, the controller's dependency on `Saab95`, and the combination of collision handling with graphical updates. Reducing these dependencies and separating responsibilities would improve high cohesion and low coupling (HCLC), make the program easier to extend and support the new design proposed in Task 4.
