# Ex.No:1(A) INTRODUCTION TO JAVA PROGRAMMING, DATA TYPES, VARIABLES AND OPERATORS

## QUESTION:

Write a Java program to demonstrate the declaration and initialization of variables of different data types and the use of arithmetic, relational, logical, and assignment operators.

## AIM:

To study Java data types, variables, and operators by implementing and executing a Java program.

## ALGORITHM :
1.	Start the program.
2.	Declare variables of primitive data types such as int, double, char, and boolean.
3.	Initialize the variables with suitable values.
4.	Perform arithmetic, relational, logical, and assignment operations using the variables.
5.	Display the variable values and results of the operations.
6.	Stop the program.



## PROGRAM:
 ```
/*
Program to implement variables and Operators using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

public class VariablesAndOperators {
    public static void main(String[] args) {
        int firstNumber = 20;
        int secondNumber = 10;
        double decimalNumber = 12.5;
        char grade = 'A';
        boolean isPassed = true;

        int sum = firstNumber + secondNumber;
        int difference = firstNumber - secondNumber;
        int product = firstNumber * secondNumber;
        double quotient = (double) firstNumber / secondNumber;

        boolean greater = firstNumber > secondNumber;
        boolean andResult = (firstNumber > secondNumber) && isPassed;

        firstNumber += 5;

        System.out.println("Integer 1: " + firstNumber);
        System.out.println("Integer 2: " + secondNumber);
        System.out.println("Decimal number: " + decimalNumber);
        System.out.println("Character: " + grade);
        System.out.println("Boolean: " + isPassed);
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);
        System.out.println("First number is greater: " + greater);
        System.out.println("Logical AND result: " + andResult);
        System.out.println("After += assignment: " + firstNumber);
    }
}
```


## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program for variables and operators was implemented and executed successfully.
