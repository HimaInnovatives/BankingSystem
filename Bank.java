import java.util.ArrayList;

public class Bank {

    private String bankName;
    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private int nextAccountNumber = 1001;

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    // Create savings account
    public void createSavingsAccount(String name, double balance) {
        SavingsAccount acc = new SavingsAccount(nextAccountNumber++, name, balance);
        accounts.add(acc);
        System.out.println("✅ Savings Account created!");
        System.out.println("   Account No: " + acc.getAccountNumber());
    }

    // Create current account
    public void createCurrentAccount(String name, double balance) {
        CurrentAccount acc = new CurrentAccount(nextAccountNumber++, name, balance);
        accounts.add(acc);
        System.out.println("✅ Current Account created!");
        System.out.println("   Account No: " + acc.getAccountNumber());
    }

    // Find account by number
    public BankAccount findAccount(int accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accountNumber)
                return acc;
        }
        return null;
    }

    // View all accounts
    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts found!");
            return;
        }
        System.out.println("\n===== ALL ACCOUNTS IN " + bankName + " =====");
        for (BankAccount acc : accounts) {
            acc.display();
        }
    }

    // Transfer money
    public void transfer(int fromAcc, int toAcc, double amount) {
        BankAccount from = findAccount(fromAcc);
        BankAccount to = findAccount(toAcc);
        if (from == null || to == null) {
            System.out.println("❌ Invalid account number!");
            return;
        }
        System.out.println("🔄 Transferring ₹" + amount +
                " from Account " + fromAcc + " to Account " + toAcc);
        from.withdraw(amount);
        to.deposit(amount);
        System.out.println("✅ Transfer complete!");
    }

    // Total bank balance
    public void showTotalBalance() {
        double total = 0;
        for (BankAccount acc : accounts)
            total += acc.getBalance();
        System.out.println("\n🏦 " + bankName + " Total Deposits: ₹" + total);
    }

    public String getBankName() {
        return bankName;
    }

    public int getTotalAccounts() {
        return accounts.size();
    }
}