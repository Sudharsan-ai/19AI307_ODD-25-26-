# Ex.No:2(B) METHODS

## QUESTION:

Write a Java program to demonstrate user-defined methods by calculating the sum of two numbers.

## AIM:

To implement methods in Java and invoke them from the `main()` method.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.util.Scanner` package.
3.	Create a class and define a method that accepts two integer values.
4.	Calculate and return the sum inside the method.
5.	Inside the `main()` method, read two numbers from the user.
6.	Call the method with the entered values.
7.	Display the returned sum.
8.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Methods using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.util.Scanner;

public class Methods {
    static int findSum(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter second number: ");
        int secondNumber = input.nextInt();

        int sum = findSum(firstNumber, secondNumber);
        System.out.println("Sum: " + sum);

        input.close();
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program using methods was implemented and executed successfully.
