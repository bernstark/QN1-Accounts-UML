import java.util.ArrayList;
import java.util.List;

public class Customer {
    // - denotes private visibility
    private String name;
    private List<Account> accounts;

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account a) {
        if (a != null) {
            accounts.add(a);
        }
    }

    public double totalWorth() {
        double total = 0.0;
        for (Account a : accounts) {
            total += a.getBalance();
        }
        return total;
    }
}