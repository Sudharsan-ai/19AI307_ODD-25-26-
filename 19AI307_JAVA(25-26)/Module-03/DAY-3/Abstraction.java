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
