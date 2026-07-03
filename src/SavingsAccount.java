public class SavingsAccount extends Account {
    // - denotes private visibility
    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        // Refuse request if it takes balance below zero
        if (amount > 0 && (balance - amount) >= 0) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void addInterest() {
        // Adds rate% of the balance to the balance
        balance += balance * (rate / 100.0);
    }
}