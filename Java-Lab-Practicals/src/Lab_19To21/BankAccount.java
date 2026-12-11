package Lab_19To21;

public class BankAccount {

    int balance = 1000;

    synchronized void deposit(int amount) {

        balance = balance + amount;

        System.out.println(
            Thread.currentThread().getName()
            + " deposited " + amount
        );

        System.out.println("Balance: " + balance);
    }

    synchronized void withdraw(int amount) {

        if (balance >= amount) {

            balance = balance - amount;

            System.out.println(
                Thread.currentThread().getName()
                + " withdrew " + amount
            );

            System.out.println("Balance: " + balance);

        } else {
            System.out.println("Insufficient balance");
        }
    }
}
