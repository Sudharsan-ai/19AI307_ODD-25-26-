# Ex.No:3(C) ABSTRACTION

## QUESTION:

Write a Java program to demonstrate abstraction using an abstract class and an implemented method.

## AIM:

To implement abstraction in Java using an abstract class and method overriding.

## ALGORITHM :
1.	Start the program.
2.	Declare an abstract class `Shape` with an abstract method `area()`.
3.	Create a `Circle` class that extends `Shape`.
4.	Override the `area()` method in `Circle` to calculate and display the circle's area.
5.	Create a `Circle` object and invoke its `area()` method.
6.	Display the calculated area and stop the program.


## PROGRAM:
 ```
/*
Program to implement a Abstraction using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

abstract class Shape {
    abstract void area();
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void area() {
        double circleArea = Math.PI * radius * radius;
        System.out.printf("Area of circle: %.2f%n", circleArea);
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Shape shape = new Circle(7);
        shape.area();
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating abstraction was implemented and executed successfully.
