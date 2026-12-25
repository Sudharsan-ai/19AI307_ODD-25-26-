# Ex.No:3(E) INNER CLASS

## QUESTION:

Write a Java program to demonstrate a non-static inner class.

## AIM:

To implement and access an inner class in Java.

## ALGORITHM :
1.	Start the program.
2.	Create an outer class named `Outer`.
3.	Declare an instance variable in the outer class.
4.	Define an inner class named `Inner` with a method to display the outer class variable.
5.	Create an object of the outer class.
6.	Create an inner class object using the outer class object.
7.	Call the inner class method and display the value.
8.	Stop the program.


## PROGRAM:
 ```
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
```

## OUTPUT:
![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating an inner class was implemented and executed successfully.
