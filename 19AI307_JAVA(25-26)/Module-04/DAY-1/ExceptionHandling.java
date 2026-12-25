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
