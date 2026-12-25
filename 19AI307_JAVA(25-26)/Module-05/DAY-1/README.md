# Ex.No:5(A) INPUTSTREAMREADER 

## QUESTION:

Write a Java program to read a line of text from the keyboard using `InputStreamReader`.

## AIM:

To implement character-based input using `InputStreamReader` and `BufferedReader` in Java.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.io` classes required for character input.
3.	Create an `InputStreamReader` connected to `System.in`.
4.	Wrap it in a `BufferedReader`.
5.	Read a line of text from the user.
6.	Display the entered text.
7.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a InputStreamReader using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class InputStreamReaderExample {
    public static void main(String[] args) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(inputStreamReader);

        System.out.print("Enter a line of text: ");
        String text = reader.readLine();

        System.out.println("You entered: " + text);
        reader.close();
    }
}
```

## OUTPUT:
![alt text](image.png)
## RESULT:

Thus, the Java program using `InputStreamReader` was implemented and executed successfully.
