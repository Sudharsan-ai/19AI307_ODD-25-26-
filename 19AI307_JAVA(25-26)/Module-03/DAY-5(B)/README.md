# Ex.No:3(F) WRAPPER CLASS

## QUESTION:

Write a Java program to demonstrate wrapper classes by converting a primitive value to an object and parsing a string.

## AIM:

To implement wrapper classes, autoboxing, and parsing in Java.

## ALGORITHM :
1.	Start the program.
2.	Declare an integer primitive variable.
3.	Convert the primitive value to an `Integer` object using autoboxing.
4.	Convert a numeric string into an integer using `Integer.parseInt()`.
5.	Display the primitive value, wrapper object, and parsed value.
6.	Stop the program.


## PROGRAM:
 ```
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
```

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating wrapper classes was implemented and executed successfully.
