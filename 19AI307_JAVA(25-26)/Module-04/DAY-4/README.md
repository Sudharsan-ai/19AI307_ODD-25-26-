# Ex.No:4(D) DESIGN PATTERN -- ABSTRACT FACTORY

## QUESTION:

Write a Java program to implement the Abstract Factory design pattern for creating matching GUI buttons and checkboxes.

## AIM:

To implement the Abstract Factory pattern in Java and create related objects without directly depending on their concrete classes.

## ALGORITHM :
1.	Start the program.
2.	Declare `Button` and `Checkbox` product interfaces.
3.	Create light-themed and dark-themed implementations of both product interfaces.
4.	Declare a `GUIFactory` interface for creating a button and a checkbox.
5.	Implement the factory interface for each theme.
6.	Create a factory and use it to create and display its matching products.
7.	Stop the program.


## PROGRAM:
 ```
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
```

## OUTPUT:
![alt text](image.png)

## RESULT:

Thus, the Abstract Factory design pattern was implemented and executed successfully.
