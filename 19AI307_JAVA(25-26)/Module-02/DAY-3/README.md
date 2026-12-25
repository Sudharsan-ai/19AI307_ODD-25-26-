# Ex.No:2(C) ACCESS SPECIFIERS

## QUESTION:

Write a Java program to demonstrate the use of public, private, and protected access specifiers.

## AIM:

To implement and understand access specifiers in Java.

## ALGORITHM :
1.	Start the program.
2.	Create a class containing public, private, and protected variables.
3.	Create public, private, and protected methods.
4.	Access public members directly from the main class.
5.	Access private members through a public method.
6.	Access the protected member through an inherited public method.
7.	Display the values of all members.
8.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Access Specifiers using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class AccessExample {
    public int publicNumber = 10;
    private int privateNumber = 20;
    protected int protectedNumber = 30;

    public void displayAll() {
        System.out.println("Public number: " + publicNumber);
        System.out.println("Private number: " + privateNumber);
        System.out.println("Protected number: " + protectedNumber);
    }
}

public class AccessSpecifiers {
    public static void main(String[] args) {
        AccessExample example = new AccessExample();

        example.displayAll();
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating access specifiers was implemented and executed successfully.
