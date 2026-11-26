# Task 3: Responsibilities (SoC and SRP)

SoC (Separation of Concern) means each class should be separated, so that each class does one thing and does it well.
SRP (Single Responsibility Principle) means that a class should have only one reason to change.

## CarView
Responsibilities: CarView builds the window and the buttons. It also handles button clicks and passes them to CarController.
Reasons to change: Someone may want the window to look smaller or bigger, or someone may want a button to do something different. So CarView has two reasons to change.

## CarController
Responsibilities: CarController sends commands like gas, brake and turn left to all the cars. It also runs the timer: every 50 ms it moves the cars and updates the screen.
Reasons to change: Someone may want the timer to be faster or slower, or someone may want to add a new button, for example honk. So CarController has two reasons to change.

## DrawPanel
Responsibilities: DrawPanel loads the car picture, tracks where the car is, and draws it on the green area.
Reasons to change: Someone may want to change the colour of the green area, or a new car is added. Right now it only has one Volvo image and one position, so every new car means editing DrawPanel.

## CarApplication
Responsibilities: CarApplication starts the program. It creates the controller, adds the starting cars, opens the window and starts the timer.
Reasons to change: Someone may want to change how the program starts, for example adding a Saab. That is only one reason, so CarApplication follows SRP.

## Car, Volvo240, Saab95
Responsibilities: Car holds the shared data and behaviour of all cars, like speed, gas and brake. Volvo240 and Saab95 handle their own details, like the trim factor and the turbo.
Reasons to change: Car only changes if the rules for how all cars work change. Volvo240 and Saab95 only change if their own model changes, for example if someone wants to add turbo to another car. Each has one reason, so they follow SRP. Car also knows nothing about the screen or the buttons.

## Which classes should we split?
CarView should be split into one part for how it looks and one part for handling button clicks. CarController should be split into one part for the timer and one part for the commands. DrawPanel should handle several cars instead of only one Volvo.

## Which classes should we fuse?
We fuse CarView's button clicks part with CarController's commands part, because both change when someone adds a new button, for example honk. We do not fuse the whole classes, only these two parts. Then CarController only keeps the timer. The other classes do not need to be fused.
