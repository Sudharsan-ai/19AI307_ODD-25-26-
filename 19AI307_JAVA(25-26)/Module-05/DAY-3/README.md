# Ex.No:5(C)  FILE HANDLING USING JAVA
## QUESTION:

Write a Java program to write text to a file and read the contents back.

## AIM:

To implement basic file writing and reading operations in Java.

## ALGORITHM :
1.	Start the program.
2.	Import the `java.io` classes required for file handling.
3.	Create a file named `sample.txt`.
4.	Write a line of text to the file using `FileWriter`.
5.	Read the file contents using `FileReader` and `BufferedReader`.
6.	Display the file contents.
7.	Close the file resources and stop the program.


## PROGRAM:
 ```
/*
Program to implement a File Handling using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingExample {
    public static void main(String[] args) throws IOException {
        String fileName = "sample.txt";
        String message = "Java file handling example.";

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(message);
        }
        System.out.println("Data written to file.");

        System.out.println("Contents of file:");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program for file handling was implemented and executed successfully.
