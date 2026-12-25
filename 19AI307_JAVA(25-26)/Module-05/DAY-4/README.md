# Ex.No:5(D) THREAD PRIORITY

## QUESTION:

Write a Java program to create two threads with different priorities and display their names and priorities.

## AIM:

To set and inspect thread priorities in Java.

## ALGORITHM :
1.	Start the program.
2.	Create a `Runnable` class that displays the current thread's name and priority.
3.	Create two threads using the runnable task.
4.	Set one thread to minimum priority and the other to maximum priority.
5.	Start both threads and wait for them to finish.
6.	Display the thread details and stop the program.


## PROGRAM:
 ```
/*
Program to implement a Thread Priority Concept using Java
Developed by: Sudharsan S
RegisterNumber: 212224040334
*/

class PriorityTask implements Runnable {
    @Override
    public void run() {
        Thread currentThread = Thread.currentThread();
        System.out.println(currentThread.getName()
                + " priority: " + currentThread.getPriority());
    }
}

public class ThreadPriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        PriorityTask task = new PriorityTask();
        Thread lowPriorityThread = new Thread(task, "Low-priority thread");
        Thread highPriorityThread = new Thread(task, "High-priority thread");

        lowPriorityThread.setPriority(Thread.MIN_PRIORITY);
        highPriorityThread.setPriority(Thread.MAX_PRIORITY);

        lowPriorityThread.start();
        highPriorityThread.start();

        lowPriorityThread.join();
        highPriorityThread.join();
    }
}
```

## OUTPUT:

![alt text](image.png)
## RESULT:

Thus, the Java program setting and displaying thread priorities was implemented and executed successfully.
