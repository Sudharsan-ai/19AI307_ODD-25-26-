/*
Program to implement a Wrapper Class using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

public class WrapperClass {
    public static void main(String[] args) {
        int primitiveNumber = 25;
        Integer wrapperNumber = primitiveNumber;
        String numberText = "42";
        int parsedNumber = Integer.parseInt(numberText);

        System.out.println("Primitive value: " + primitiveNumber);
        System.out.println("Wrapper object value: " + wrapperNumber);
        System.out.println("Parsed integer value: " + parsedNumber);
    }
}
