package Lab_12To18;


public class Main {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        // NEW state
        System.out.println("Thread 1 State: " + t1.getState());
        System.out.println("Thread 2 State: " + t2.getState());

        // Starting threads
        t1.start();
        t2.start();

        try {
            // Allow threads to start sleeping
            Thread.sleep(500);

            // Display thread states
            System.out.println("Thread 1 State: " + t1.getState());
            System.out.println("Thread 2 State: " + t2.getState());

            // Interrupt first thread
            t1.interrupt();

            // Join method
            t1.join();
            t2.join();

        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        // TERMINATED state
        System.out.println("Thread 1 State: " + t1.getState());
        System.out.println("Thread 2 State: " + t2.getState());

        System.out.println("Main thread completed");
    }
}
