# Ex.No:1(E) STRINGS AND MATH FUNCTION

## QUESTION:

Write a Java program to demonstrate string operations and mathematical functions.

## AIM:

To implement string methods and mathematical functions using Java.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.util.Scanner` package.
3.	Create a `Scanner` object to read input from the user.
4.	Read a string and two integer values from the user.
5.	Perform string operations such as length, uppercase conversion, and substring extraction.
6.	Use mathematical functions such as `sqrt()`, `pow()`, and `abs()`.
7.	Display the string operations and mathematical results.
8.	Close the `Scanner` object and stop the program.


## PROGRAM:
 ```
/*
Program to implement a Strings and Math Function using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.util.Scanner;

public class StringsAndMath {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.nextLine();

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.print("Enter another number: ");
        int base = input.nextInt();

        System.out.println("Original string: " + text);
        System.out.println("String length: " + text.length());
        System.out.println("Uppercase string: " + text.toUpperCase());
        System.out.println("Substring: " + text.substring(0, Math.min(3, text.length())));
        System.out.println("Square root: " + Math.sqrt(number));
        System.out.println("Absolute value: " + Math.abs(-number));
        System.out.println("Power value: " + Math.pow(base, 2));

        input.close();
    }
}
```


## OUTPUT:
![alt text](image.png)

## RESULT:

Thus, the Java program using string operations and mathematical functions was implemented and executed successfully.
