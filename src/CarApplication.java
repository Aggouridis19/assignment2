void main() {
    // Instance of this class
    CarController cc = new CarController();

    // TODO uncomment, and adapt if necessary
    Volvo240 volvo = new Volvo240();
    volvo.setPosition(0,0);
    cc.cars.add(volvo);
    Saab95 saab = new Saab95();
    saab.setPosition(0, 100);
    cc.cars.add(saab);

    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.frame.drawPanel.addCar(saab, cc.frame.drawPanel.saabImage);
    cc.frame.drawPanel.addCar(volvo, cc.frame.drawPanel.volvoImage);
    cc.startTimer();
}