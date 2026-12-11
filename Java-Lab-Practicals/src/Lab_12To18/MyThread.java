package Lab_12To18;

public class MyThread extends Thread {

    public void run() {

        try {
            System.out.println(getName() + " is running");

            // Yield method
            Thread.yield();

            // Sleep method
            System.out.println(getName() + " is sleeping");
            Thread.sleep(5000);

            System.out.println(getName() + " completed");

        } catch (InterruptedException e) {

            System.out.println(getName() + " was interrupted");
        }
    }
}
