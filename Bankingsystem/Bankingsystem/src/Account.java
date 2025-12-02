import java.io.Serializable;
import java.util.ArrayList;

public class Account implements Serializable {
    private double balance;
    private ArrayList<String> transactions = new ArrayList<>();

    public Account() {
        this.balance = 0.0;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: ₹" + amount);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        transactions.add("Withdrawn: ₹" + amount);
        return true;
    }

    public void transfer(Account receiver, double amount) {
        withdraw(amount);
        receiver.deposit(amount);
        transactions.add("Transferred: ₹" + amount);
    }

    public ArrayList<String> getTransactions() {
        return transactions;
    }
}
