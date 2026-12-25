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
