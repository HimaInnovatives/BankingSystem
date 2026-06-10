public class CurrentAccount extends BankAccount {

    private double overdraftLimit;

    // Constructor
    public CurrentAccount(int accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance, "Current Account");
        this.overdraftLimit = 10000.0;
    }

    // Override withdraw — allows overdraft
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }
        if (amount > getBalance() + overdraftLimit) {
            System.out.println("❌ Exceeds overdraft limit!");
            System.out.println("   Available (with overdraft): ₹"
                    + (getBalance() + overdraftLimit));
            return;
        }
        // Use parent withdraw if sufficient balance
        if (amount <= getBalance()) {
            super.withdraw(amount);
        } else {
            double overdraftUsed = amount - getBalance();
            super.withdraw(getBalance());
            System.out.println("⚠️ Overdraft used: ₹" + overdraftUsed);
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Overdraft Limit: ₹" + overdraftLimit);
        System.out.println("================================");
    }
}