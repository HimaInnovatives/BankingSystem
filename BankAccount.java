public class BankAccount {

    private int accountNumber;
    private String ownerName;
    private double balance;
    private String accountType;

    // Constructor
    public BankAccount(int accountNumber, String ownerName,
            double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.accountType = accountType;
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount! Must be greater than 0.");
            return;
        }
        balance += amount;
        System.out.println("✅ Deposited: ₹" + amount);
        System.out.println("   New Balance: ₹" + balance);
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient balance!");
            System.out.println("   Available: ₹" + balance);
            return;
        }
        balance -= amount;
        System.out.println("✅ Withdrawn: ₹" + amount);
        System.out.println("   Remaining Balance: ₹" + balance);
    }

    // Display account details
    public void display() {
        System.out.println("================================");
        System.out.println("Account No : " + accountNumber);
        System.out.println("Owner      : " + ownerName);
        System.out.println("Type       : " + accountType);
        System.out.println("Balance    : ₹" + balance);
        System.out.println("================================");
    }
}