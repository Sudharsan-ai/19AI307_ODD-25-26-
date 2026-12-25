# Ex.No:4(B)  IMPLEMENT SOLID PRINCIPLES IN JAVA PROGRAM 

## QUESTION:

Write a Java program to demonstrate SOLID principles using a payment-processing example.

## AIM:

To apply the Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, and Dependency Inversion principles in Java.

## ALGORITHM :
1.	Start the program.
2.	Declare a `PaymentMethod` interface with a payment operation.
3.	Create separate card and UPI payment classes that implement the interface.
4.	Create a `PaymentProcessor` that depends on the `PaymentMethod` interface.
5.	Create a separate `ReceiptPrinter` class to display the receipt.
6.	Pass a payment implementation to the processor and process a payment.
7.	Print the receipt and stop the program.


## PROGRAM:
 ```
/*
Program to implement a SOLID Principles in Java Program
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

interface PaymentMethod {
    void pay(double amount);
}

class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using card.");
    }
}

class UpiPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI.");
    }
}

class PaymentProcessor {
    private final PaymentMethod paymentMethod;

    PaymentProcessor(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    void processPayment(double amount) {
        paymentMethod.pay(amount);
    }
}

class ReceiptPrinter {
    void printReceipt(double amount) {
        System.out.println("Receipt amount: Rs. " + amount);
    }
}

public class SolidPrinciplesDemo {
    public static void main(String[] args) {
        double amount = 500.0;
        PaymentMethod paymentMethod = new CardPayment();
        PaymentProcessor processor = new PaymentProcessor(paymentMethod);
        ReceiptPrinter receiptPrinter = new ReceiptPrinter();

        processor.processPayment(amount);
        receiptPrinter.printReceipt(amount);
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating SOLID principles through payment processing was implemented and executed successfully.
