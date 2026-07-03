public abstract class Account implements Statement {
    // # denotes protected visibility
    protected String accountNo;
    protected double balance;

    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // {abstract} method must be implemented by subclasses
    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    // Implementation of the interface method
    @Override
    public String generateStatement() {
        return "Account Number: " + accountNo + ", Current Balance: UGX " + balance;
    }
}