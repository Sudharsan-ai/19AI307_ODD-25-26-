/*
Program to implement a Methods using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

import java.util.Scanner;

public class Methods {
    static int findSum(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter second number: ");
        int secondNumber = input.nextInt();

        int sum = findSum(firstNumber, secondNumber);
        System.out.println("Sum: " + sum);

        input.close();
    }
}
