package Lab_22To24;

public class Counter {

    int count = 0;

    // Without synchronization
    void incrementUnsafe() {

        int temp = count;

        Thread.yield();

        count = temp + 1;
    }

    // With synchronization
    synchronized void incrementSafe() {

        count++;
    }
}
