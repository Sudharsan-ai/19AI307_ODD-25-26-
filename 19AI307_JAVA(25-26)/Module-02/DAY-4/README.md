# Ex.No:2(D) VARIABLE SCOPE AND CONSTRUCTOR

## QUESTION:

Write a Java program to demonstrate variable scope and constructor usage.

## AIM:

To implement constructors and understand local, instance, and static variable scope in Java.

## ALGORITHM :
1.	Start the program.
2.	Create a class containing a static variable and an instance variable.
3.	Define a constructor to initialize the instance variable.
4.	Create a method containing a local variable.
5.	Create objects of the class using the constructor.
6.	Display the static, instance, and local variables.
7.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Variable scope and Constructor using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class VariableScope {
    static String course = "Java Programming";
    String studentName;

    VariableScope(String name) {
        studentName = name;
    }

    void displayDetails() {
        int rollNumber = 25;

        System.out.println("Course: " + course);
        System.out.println("Student name: " + studentName);
        System.out.println("Roll number: " + rollNumber);
    }
}

public class VariableScopeAndConstructor {
    public static void main(String[] args) {
        VariableScope student = new VariableScope("Sudharsan S");
        student.displayDetails();
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating variable scope and constructors was implemented and executed successfully.
