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
