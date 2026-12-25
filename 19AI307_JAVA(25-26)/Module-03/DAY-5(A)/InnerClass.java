/*
Program to implement a InnerClass using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class Outer {
    private final String message = "Accessing the outer class variable";

    class Inner {
        void display() {
            System.out.println(message);
        }
    }
}

public class InnerClass {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.display();
    }
}
