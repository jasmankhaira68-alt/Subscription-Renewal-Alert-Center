package Lab_25To27;

public class Producer extends Thread {

    Buffer b;

    Producer(Buffer b) {
        this.b = b;
    }

    public void run() {

        try {
            for (int i = 1; i <= 5; i++) {
                b.produce(i);
            }
        } catch (InterruptedException e) {
            System.out.println("Producer interrupted");
            Thread.currentThread().interrupt();
        }
    }
}
