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
