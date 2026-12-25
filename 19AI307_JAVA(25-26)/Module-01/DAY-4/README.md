# Ex.No:1(D) ARRAYS

## QUESTION:

Write a Java program to demonstrate array concepts by reading five integer elements from the user and calculating their sum.

## AIM:

To study arrays in Java by declaring, initializing, reading, and processing array elements.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.util.Scanner` package.
3.	Create a `Scanner` object to read input from the user.
4.	Declare an integer array of size five.
5.	Read five elements into the array using a `for` loop.
6.	Calculate the sum of all array elements using another `for` loop.
7.	Display the array elements and their sum.
8.	Close the `Scanner` object and stop the program.


## PROGRAM:
 ```
/*
Program to implement a Array concept using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.util.Scanner;

public class ArrayConcept {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        int sum = 0;

        System.out.println("Enter 5 integer elements:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
            sum += numbers[i];
        }

        System.out.print("Array elements: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println("\nSum of array elements: " + sum);
        input.close();
    }
}
```


## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java array program was implemented and executed successfully.
