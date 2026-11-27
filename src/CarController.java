import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;
    // TODO A list of cars, modify if needed
    ArrayList<Car> cars = new ArrayList<>();

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            for (Car car : cars) {
                car.move();
                double x = car.getX();
                double y = car.getY();
                int carWidth = frame.drawPanel.getCarWidth(car);
                int carHeight = frame.drawPanel.getCarHeight(car);
                int panelWidth = frame.drawPanel.getWidth();
                int panelHeight = frame.drawPanel.getHeight();
                if (x<0 || x + carWidth > panelWidth || y<0 || y + carHeight > panelHeight){
                    car.stopEngine();
                    if (x < 0) {
                        x = 0;
                    }
                    if (x + carWidth > panelWidth){
                        x = panelWidth - carWidth;
                    }
                    if (y<0){
                        y=0;
                    }
                    if (y + carHeight > panelHeight) {
                        y = panelHeight - carHeight;
                    }
                    car.setPosition(x,y);
                    car.turnLeft();
                    car.turnLeft();
                    car.startEngine();
                }
            }
            // repaint() calls the paintComponent method of the panel
            frame.drawPanel.repaint();
        }
    }
    void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }
    void brake (int amount)
    {
        double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }
    void turnLeft ()
    {
        for (Car car : cars) {
            car.turnLeft();
        }
    }
    void turnRight ()
    {
        for (Car car : cars) {
            car.turnRight();
        }
    }
    void startEngine()
    {
        for (Car car : cars) {
            car.startEngine();
        }
    }
    void stopEngine()
    {
        for (Car car : cars) {
            car.stopEngine();
        }
    }
    void turboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95) {
                Saab95 saab = (Saab95) car;
                saab.setTurboOn();
            }
        }
    }
    void turboOff(){
        for (Car car : cars) {
            if (car instanceof Saab95) {
                Saab95 saab = (Saab95) car;
                saab.setTurboOff();
            }
        }
    }

}
