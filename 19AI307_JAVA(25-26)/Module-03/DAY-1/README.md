# Ex.No:3(A) INHERITANCE AND AGGREGATION

## QUESTION:

Write a Java program to demonstrate inheritance and aggregation using classes.

## AIM:

To implement inheritance and aggregation concepts in Java.

## ALGORITHM :
1.	Start the program.
2.	Create a base class `Person` containing common details.
3.	Create a derived class `Student` that inherits from `Person` using `extends`.
4.	Create an `Address` class and include an `Address` object inside `Student` to demonstrate aggregation.
5.	Define a constructor for each class and initialize the required details.
6.	Create a `Student` object and display the combined details.
7.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Inheritance and Aggregation using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Address {
    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student extends Person {
    Address address;

    Student(String name, Address address) {
        super(name);
        this.address = address;
    }

    void displayDetails() {
        System.out.println("Student name: " + name);
        System.out.println("City: " + address.city);
    }
}

public class InheritanceAndAggregation {
    public static void main(String[] args) {
        Address address = new Address("Chennai");
        Student student = new Student("Sudharsan S", address);
        student.displayDetails();
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating inheritance and aggregation was implemented and executed successfully.
