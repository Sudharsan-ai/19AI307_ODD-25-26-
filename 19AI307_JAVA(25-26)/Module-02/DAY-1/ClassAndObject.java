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
