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
