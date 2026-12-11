package Lab_22To24;

public class CounterThread extends Thread {

    Counter c;
    boolean safe;

    CounterThread(Counter c, boolean safe) {

        this.c = c;
        this.safe = safe;
    }

    public void run() {

        for (int i = 0; i < 10000; i++) {

            if (safe) {
                c.incrementSafe();
            } else {
                c.incrementUnsafe();
            }
        }
    }
}
