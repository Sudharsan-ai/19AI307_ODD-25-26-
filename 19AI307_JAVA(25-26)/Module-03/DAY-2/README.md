# Ex.No:3(b) POLYMORPHISM

## QUESTION:

Write a Java program to demonstrate polymorphism using method overloading and method overriding.

## AIM:

To implement compile-time and runtime polymorphism in Java.

## ALGORITHM :
1.	Start the program.
2.	Create a base class `Shape` with a method `area()`.
3.	Create derived classes `Rectangle` and `Circle` that override the `area()` method.
4.	Define overloaded `display()` methods in the `Rectangle` class.
5.	Create objects of the base and derived classes.
6.	Invoke the methods and demonstrate method overloading and overriding.
7.	Display the calculated areas.
8.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Polymorphism using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class Shape {
    void area() {
        System.out.println("Area of shape");
    }
}

class Rectangle extends Shape {
    void area() {
        System.out.println("Area of rectangle: " + (10 * 5));
    }

    void display(int side) {
        System.out.println("Square side: " + side);
    }

    void display(int length, int breadth) {
        System.out.println("Rectangle length: " + length + ", breadth: " + breadth);
    }
}

class Circle extends Shape {
    void area() {
        System.out.println("Area of circle: " + (3.14 * 7 * 7));
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle();
        Shape circle = new Circle();
        Rectangle shape = new Rectangle();

        rectangle.area();
        circle.area();
        shape.display(10);
        shape.display(10, 5);
    }
}
```

## OUTPUT:
![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating method overloading and overriding was implemented and executed successfully.
