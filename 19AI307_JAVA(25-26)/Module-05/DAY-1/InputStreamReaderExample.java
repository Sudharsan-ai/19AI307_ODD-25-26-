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
