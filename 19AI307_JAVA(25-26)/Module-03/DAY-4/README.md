# Ex.No:3(D)    INTERFACE 

## QUESTION:

Write a Java program to demonstrate an interface by calculating the area of a rectangle.

## AIM:

To implement an interface in Java and define its method in a class.

## ALGORITHM :
1.	Start the program.
2.	Declare an interface `Shape` with a method to calculate area.
3.	Create a `Rectangle` class that implements the `Shape` interface.
4.	Define the area calculation method in the `Rectangle` class.
5.	Create a `Rectangle` object with length and breadth values.
6.	Invoke the method and display the rectangle's area.
7.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Interface using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

interface Shape {
    double calculateArea();
}

class Rectangle implements Shape {
    private final double length;
    private final double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public double calculateArea() {
        return length * breadth;
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(10, 5);
        System.out.println("Area of rectangle: " + rectangle.calculateArea());
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating an interface was implemented and executed successfully.
