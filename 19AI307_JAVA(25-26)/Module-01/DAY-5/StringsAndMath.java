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
