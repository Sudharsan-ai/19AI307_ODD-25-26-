/*
Program to implement a Access Specifiers using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class AccessExample {
    public int publicNumber = 10;
    private int privateNumber = 20;
    protected int protectedNumber = 30;

    public void displayAll() {
        System.out.println("Public number: " + publicNumber);
        System.out.println("Private number: " + privateNumber);
        System.out.println("Protected number: " + protectedNumber);
    }
}

public class AccessSpecifiers {
    public static void main(String[] args) {
        AccessExample example = new AccessExample();

        example.displayAll();
    }
}
