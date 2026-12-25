# Ex.No:2(A) CLASS AND OBJECT

## QUESTION:

Write a Java program to demonstrate a class and object by storing and displaying student details.

## AIM:

To implement the concept of classes and objects in Java.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.util.Scanner` package.
3.	Create a class named `Student` with variables for name and register number.
4.	Define a method to assign and display the student details.
5.	Inside the `main()` method, create an object of the `Student` class.
6.	Read the student name and register number through the object.
7.	Display the entered student details.
8.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Class and Objects using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.util.Scanner;

class Student {
    String name;
    String registerNumber;

    void readDetails(Scanner input) {
        System.out.print("Enter student name: ");
        name = input.nextLine();

        System.out.print("Enter register number: ");
        registerNumber = input.nextLine();
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Register Number: " + registerNumber);
    }
}

public class ClassAndObject {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Student student = new Student();

        student.readDetails(input);
        student.displayDetails();

        input.close();
    }
}
```


## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program using a class and object was implemented and executed successfully.
