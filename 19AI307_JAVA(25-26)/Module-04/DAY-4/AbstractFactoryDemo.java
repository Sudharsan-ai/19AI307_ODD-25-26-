/*
Program to implement a Abstract Factory Pattern using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

interface Button {
    void display();
}

interface Checkbox {
    void display();
}

class LightButton implements Button {
    public void display() {
        System.out.println("Light button");
    }
}

class LightCheckbox implements Checkbox {
    public void display() {
        System.out.println("Light checkbox");
    }
}

class DarkButton implements Button {
    public void display() {
        System.out.println("Dark button");
    }
}

class DarkCheckbox implements Checkbox {
    public void display() {
        System.out.println("Dark checkbox");
    }
}

interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class LightFactory implements GUIFactory {
    public Button createButton() {
        return new LightButton();
    }

    public Checkbox createCheckbox() {
        return new LightCheckbox();
    }
}

class DarkFactory implements GUIFactory {
    public Button createButton() {
        return new DarkButton();
    }

    public Checkbox createCheckbox() {
        return new DarkCheckbox();
    }
}

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        GUIFactory factory = new LightFactory();
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();

        button.display();
        checkbox.display();
    }
}
