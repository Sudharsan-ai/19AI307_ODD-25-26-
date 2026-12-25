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
