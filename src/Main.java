public class Main {
    public static void main(String[] args) {
        // 1. Create a new customer
        Customer customer = new Customer("Alinaitwe Bernabe");

        // 2. Create a Savings Account (Opening: 50,000 | Rate: 5%)
        SavingsAccount savings = new SavingsAccount("SAV-001", 50000.0, 5.0);

        // 3. Create a Current Account (Opening: 20,000 | Overdraft limit: 10,000)
        CurrentAccount current = new CurrentAccount("CUR-002", 20000.0, 10000.0);

        // Add accounts to the customer's portfolio
        customer.addAccount(savings);
        customer.addAccount(current);

        // --- Test Savings Account ---
        System.out.println("--- Testing Savings Account ---");
        System.out.println(savings.generateStatement());

        savings.deposit(10000.0);
        System.out.println("Balance after 10,000 deposit: UGX " + savings.getBalance());

        boolean withdrawSavings = savings.withdraw(70000.0); // Should fail (insufficient funds)
        System.out.println("Attempted to withdraw 70,000. Successful? " + withdrawSavings);

        savings.addInterest();
        System.out.println("Balance after adding 5% interest: UGX " + savings.getBalance());

        // --- Test Current Account ---
        System.out.println("\n--- Testing Current Account ---");
        System.out.println(current.generateStatement());

        boolean withdrawCurrent = current.withdraw(25000.0); // Should succeed (dips into overdraft)
        System.out.println("Attempted to withdraw 25,000. Successful? " + withdrawCurrent);
        System.out.println("Balance after withdrawal: UGX " + current.getBalance());

        // --- Test Customer Total Worth ---
        System.out.println("\n--- Customer Summary ---");
        System.out.println("Total worth across all accounts for " + customer.totalWorth());
    }
}
