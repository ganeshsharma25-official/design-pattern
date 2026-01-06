package pojos;

public class ThreadExample {
    // This variable lives on the HEAP.
    // All threads in this PROCESS can see and change it.
    private static int sharedCounter = 0;

    public static void main(String[] args) {
        // Task for our 'workers' (threads)
        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                sharedCounter++; // Sharing the same resource
                // increment();
            }
            System.out.println(Thread.currentThread().getName() + " finished.");
        };

        // Creating two threads within the SAME process
        Thread thread1 = new Thread(task, "Worker-1");
        Thread thread2 = new Thread(task, "Worker-2");

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Because they shared the same memory, the result reflects both actions
        System.out.println("Final Counter Value: " + sharedCounter);
    }

    public synchronized static void increment() {
        sharedCounter++;
    }
}