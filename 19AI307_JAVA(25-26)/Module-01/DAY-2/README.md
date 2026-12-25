# Ex.No:1(B) CONDITIONAL STATEMENT

## QUESTION:

Write a Java program to check whether a number entered by the user is positive, negative, or zero using conditional statements.

## AIM:

To implement conditional statements in Java using `if`, `else if`, and `else`.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.util.Scanner` package.
3.	Create a `Scanner` object to read input from the user.
4.	Read an integer number from the user.
5.	Check whether the number is greater than zero, less than zero, or equal to zero.
6.	Display the corresponding result.
7.	Close the `Scanner` object and stop the program.


## PROGRAM:
 ```
/*
Program to implement a conditional statement using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.util.Scanner;

public class ConditionalStatement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number > 0) {
            System.out.println("The number is positive.");
        } else if (number < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }

        input.close();
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program using conditional statements was implemented and executed successfully.
