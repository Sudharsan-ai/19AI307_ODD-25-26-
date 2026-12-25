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
