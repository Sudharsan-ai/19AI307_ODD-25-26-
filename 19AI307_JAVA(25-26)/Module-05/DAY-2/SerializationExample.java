/*
Program to implement a Serialization and Deserialization using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private final String registerNumber;

    Student(String name, String registerNumber) {
        this.name = name;
        this.registerNumber = registerNumber;
    }

    void displayDetails() {
        System.out.println("Student name: " + name);
        System.out.println("Register number: " + registerNumber);
    }
}

public class SerializationExample {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student student = new Student("Sudharsan S", "212224040334");

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream("student.ser"))) {
            output.writeObject(student);
        }
        System.out.println("Student object serialized.");

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream("student.ser"))) {
            Student restoredStudent = (Student) input.readObject();
            System.out.println("Student object deserialized:");
            restoredStudent.displayDetails();
        }
    }
}
