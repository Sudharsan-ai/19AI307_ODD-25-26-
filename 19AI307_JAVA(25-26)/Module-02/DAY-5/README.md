# Ex.No:2(E) ACCESS MODIFIERS

## QUESTION:

Write a Java program to demonstrate public, private, protected, and default access modifiers.

## AIM:

To implement and understand access modifiers in Java classes and methods.

## ALGORITHM :
1.	Start the program.
2.	Create a class containing variables with public, private, protected, and default access modifiers.
3.	Create public, private, protected, and default methods.
4.	Access public members and default members from the same package.
5.	Access private members through a public method.
6.	Access the protected member through a public method.
7.	Display the values of all variables.
8.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Access Modifiers using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class AccessModifierExample {
    public int publicNumber = 10;
    private int privateNumber = 20;
    protected int protectedNumber = 30;
    int defaultNumber = 40;

    public void displayAll() {
        System.out.println("Public number: " + publicNumber);
        System.out.println("Private number: " + privateNumber);
        System.out.println("Protected number: " + protectedNumber);
        System.out.println("Default number: " + defaultNumber);
    }
}

public class AccessModifiers {
    public static void main(String[] args) {
        AccessModifierExample example = new AccessModifierExample();
        example.displayAll();
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating access modifiers was implemented and executed successfully.
