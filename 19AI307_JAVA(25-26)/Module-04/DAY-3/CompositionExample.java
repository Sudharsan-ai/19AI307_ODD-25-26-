/*
Program to implement a Composition Concepts in Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class Engine {
    void start() {
        System.out.println("Engine status: Started");
    }
}

class Car {
    private final Engine engine;

    Car() {
        engine = new Engine();
    }

    void displayDetails() {
        System.out.println("Car: Sedan");
        engine.start();
    }
}

public class CompositionExample {
    public static void main(String[] args) {
        Car car = new Car();
        car.displayDetails();
    }
}
