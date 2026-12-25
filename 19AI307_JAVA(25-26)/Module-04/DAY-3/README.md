# Ex.No:4(C)  COMPOSITION IN JAVA

## QUESTION:

Write a Java program to demonstrate composition by creating a car that owns an engine object.

## AIM:

To implement composition in Java, where one class contains and manages an object of another class.

## ALGORITHM :
1.	Start the program.
2.	Create an `Engine` class with a method to display engine status.
3.	Create a `Car` class that creates and stores an `Engine` object as a part of itself.
4.	Define a method in `Car` to display car details and engine status.
5.	Create a `Car` object and call its display method.
6.	Stop the program.


## PROGRAM:
 ```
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
```

## OUTPUT:
![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating composition was implemented and executed successfully.
