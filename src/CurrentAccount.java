public class CurrentAccount extends Account {
    // - denotes private visibility
    private double overdraft;

    public static void main(String[] args){

    }

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        // May take balance negative but only as far as overdraft limit
        if (amount > 0 && (balance - amount) >= -overdraft) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
