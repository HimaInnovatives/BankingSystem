public class SavingsAccount extends BankAccount {

    private double interestRate;
    private static final double MIN_BALANCE = 500.0;

    // Constructor
    public SavingsAccount(int accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance, "Savings Account");
        this.interestRate = 4.0; // 4% interest
    }

    // Override withdraw — minimum balance check
    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount < MIN_BALANCE) {
            System.out.println("❌ Cannot withdraw! Minimum balance of ₹"
                    + MIN_BALANCE + " must be maintained.");
            System.out.println("   Current Balance: ₹" + getBalance());
            return;
        }
        super.withdraw(amount);
    }

    // Add interest
    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);
        System.out.println("💰 Interest added at " + interestRate + "%");
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Interest Rate : " + interestRate + "%");
        System.out.println("Min Balance   : ₹" + MIN_BALANCE);
        System.out.println("================================");
    }
}