# Ex.No:5(E) MULTITHREADING -SYNCHRONIZATION

## QUESTION:

Write a Java program to demonstrate synchronization by having multiple threads safely increment a shared counter.

## AIM:

To prevent race conditions by synchronizing access to shared data in Java.

## ALGORITHM :
1.	Start the program.
2.	Create a `Counter` class with a shared integer variable.
3.	Declare a synchronized method to increment the counter.
4.	Create a `Runnable` task that increments the counter repeatedly.
5.	Create and start two threads using the same task.
6.	Wait for both threads to finish.
7.	Display the final counter value.
8.	Stop the program.


## PROGRAM:
 ```
/*
Program to implement a Synchronization concept using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class Counter {
    private int count = 0;

    synchronized void increment() {
        count++;
    }

    int getCount() {
        return count;
    }
}

class CounterTask implements Runnable {
    private final Counter counter;

    CounterTask(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }
}

public class SynchronizationDemo {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread firstThread = new Thread(new CounterTask(counter));
        Thread secondThread = new Thread(new CounterTask(counter));

        firstThread.start();
        secondThread.start();

        firstThread.join();
        secondThread.join();

        System.out.println("Final counter value: " + counter.getCount());
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:

Thus, the Java program demonstrating multithreading synchronization was implemented and executed successfully.
