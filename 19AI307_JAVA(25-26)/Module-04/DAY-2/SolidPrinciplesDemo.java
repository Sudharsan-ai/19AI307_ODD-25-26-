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
