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
