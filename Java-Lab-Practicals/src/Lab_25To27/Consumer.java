package Lab_25To27;

public class Consumer extends Thread {

    Buffer b;

    Consumer(Buffer b) {
        this.b = b;
    }

    public void run() {

        try {
            for (int i = 1; i <= 5; i++) {
                b.consume();
            }
        } catch (InterruptedException e) {
            System.out.println("Consumer interrupted");
            Thread.currentThread().interrupt();
        }
    }
}
