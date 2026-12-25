/*
Program to implement a Access Modifiers using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class AccessModifierExample {
    public int publicNumber = 10;
    private int privateNumber = 20;
    protected int protectedNumber = 30;
    int defaultNumber = 40;

    public void displayAll() {
        System.out.println("Public number: " + publicNumber);
        System.out.println("Private number: " + privateNumber);
        System.out.println("Protected number: " + protectedNumber);
        System.out.println("Default number: " + defaultNumber);
    }
}

public class AccessModifiers {
    public static void main(String[] args) {
        AccessModifierExample example = new AccessModifierExample();
        example.displayAll();
    }
}
