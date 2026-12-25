# Ex.No:4(A) EXCEPTION HANDLING

## QUESTION:

Write a Java program to demonstrate exception handling when dividing two integers.

## AIM:

To handle runtime errors using `try`, `catch`, and `finally` blocks in Java.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.util.Scanner` package.
3.	Create a `Scanner` object and read two integers from the user.
4.	Perform division inside a `try` block.
5.	Catch and handle `ArithmeticException` if the divisor is zero.
6.	Use a `finally` block to display a completion message and close the scanner.
7.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Exception Handling using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.util.Scanner;

public class ExceptionHandling {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter numerator: ");
        int numerator = input.nextInt();

        System.out.print("Enter denominator: ");
        int denominator = input.nextInt();

        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException exception) {
            System.out.println("Error: Cannot divide by zero.");
        } finally {
            System.out.println("Division operation completed.");
            input.close();
        }
    }
}
```

## OUTPUT:
![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating exception handling was implemented and executed successfully.
