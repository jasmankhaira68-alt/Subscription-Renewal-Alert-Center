package Lab_19To21;

public class BankTransaction extends Thread {

    BankAccount account;
    int amount;
    String type;

    BankTransaction(BankAccount account, int amount, String type) {

        this.account = account;
        this.amount = amount;
        this.type = type;
    }

    public void run() {

        if (type.equals("deposit")) {
            account.deposit(amount);
        } else {
            account.withdraw(amount);
        }
    }
}

