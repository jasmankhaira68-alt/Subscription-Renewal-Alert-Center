package Lab_22To24;

public class Main {

    public static void main(String[] args) {

        Counter c = new Counter();

        // Without synchronization
        CounterThread t1 = new CounterThread(c, false);
        CounterThread t2 = new CounterThread(c, false);

        System.out.println("Without Synchronization:");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Final Count: " + c.count);

        // Reset counter
        c.count = 0;

        // With synchronization
        CounterThread t3 = new CounterThread(c, true);
        CounterThread t4 = new CounterThread(c, true);

        System.out.println("\nWith Synchronization:");

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Final Count: " + c.count);
    }
}
