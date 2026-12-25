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
