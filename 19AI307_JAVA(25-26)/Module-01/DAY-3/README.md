# Ex.No:1(C) LOOPING STATEMENT

## QUESTION:

Write a Java program to demonstrate looping statements by reading a number and printing its multiplication table.

## AIM:

To implement looping statements in Java using a `for` loop.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.util.Scanner` package.
3.	Create a `Scanner` object to read input from the user.
4.	Read an integer number from the user.
5.	Use a `for` loop with the counter ranging from 1 to 10.
6.	Multiply the entered number by the loop counter and display the result.
7.	Close the `Scanner` object and stop the program.


## PROGRAM:
 ```
/*
Program to implement a Looping Statement using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.util.Scanner;

public class LoopingStatement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }

        input.close();
    }
}
```


## OUTPUT:

![alt text](image.png)
## RESULT:

Thus, the Java program using a looping statement was implemented and executed successfully.
