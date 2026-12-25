# Ex.No:4(D) DESIGN PATTERN  ---- BEHAVIOUR PATTERN

## QUESTION:

Write a Java program to demonstrate the Strategy behavioral design pattern using interchangeable notification methods.

## AIM:

To implement the Strategy pattern so an object can use different behaviors through a common interface.

## ALGORITHM :
1.	Start the program.
2.	Declare a `NotificationStrategy` interface with a `send()` method.
3.	Create email and SMS classes that implement the notification interface.
4.	Create a `NotificationService` class that accepts a notification strategy.
5.	Create the service with an email strategy and send a notification.
6.	Change the strategy to SMS and send another notification.
7.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Behaviour Pattern using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

interface NotificationStrategy {
    void send(String message);
}

class EmailNotification implements NotificationStrategy {
    @Override
    public void send(String message) {
        System.out.println("Email notification: " + message);
    }
}

class SMSNotification implements NotificationStrategy {
    @Override
    public void send(String message) {
        System.out.println("SMS notification: " + message);
    }
}

class NotificationService {
    private NotificationStrategy strategy;

    void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    void notify(String message) {
        strategy.send(message);
    }
}

public class StrategyPatternDemo {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.setStrategy(new EmailNotification());
        service.notify("Your order has been confirmed.");

        service.setStrategy(new SMSNotification());
        service.notify("Your order is ready for pickup.");
    }
}
```

## OUTPUT:
![alt text](image.png)

## RESULT:

Thus, the Strategy behavioral design pattern was implemented and executed successfully.
