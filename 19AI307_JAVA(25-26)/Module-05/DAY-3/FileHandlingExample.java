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
