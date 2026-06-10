import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank("HimaInnovatives Bank");

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║    WELCOME TO HIMAINNOVATIVES    ║");
        System.out.println("║           BANK SYSTEM            ║");
        System.out.println("╚══════════════════════════════════╝");

        int choice;
        do {
            System.out.println("\n========= MAIN MENU =========");
            System.out.println("1.  Create Savings Account");
            System.out.println("2.  Create Current Account");
            System.out.println("3.  Deposit Money");
            System.out.println("4.  Withdraw Money");
            System.out.println("5.  Check Balance");
            System.out.println("6.  Transfer Money");
            System.out.println("7.  View All Accounts");
            System.out.println("8.  Total Bank Balance");
            System.out.println("9.  Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter your name: ");
                    String sName = sc.nextLine();
                    System.out.print("Initial deposit amount: ₹");
                    double sBalance = sc.nextDouble();
                    bank.createSavingsAccount(sName, sBalance);
                    break;

                case 2:
                    System.out.print("Enter your name: ");
                    String cName = sc.nextLine();
                    System.out.print("Initial deposit amount: ₹");
                    double cBalance = sc.nextDouble();
                    bank.createCurrentAccount(cName, cBalance);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int depAcc = sc.nextInt();
                    BankAccount depAccount = bank.findAccount(depAcc);
                    if (depAccount != null) {
                        System.out.print("Enter amount to deposit: ₹");
                        double depAmount = sc.nextDouble();
                        depAccount.deposit(depAmount);
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int witAcc = sc.nextInt();
                    BankAccount witAccount = bank.findAccount(witAcc);
                    if (witAccount != null) {
                        System.out.print("Enter amount to withdraw: ₹");
                        double witAmount = sc.nextDouble();
                        witAccount.withdraw(witAmount);
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int balAcc = sc.nextInt();
                    BankAccount balAccount = bank.findAccount(balAcc);
                    if (balAccount != null) {
                        balAccount.display();
                    } else {
                        System.out.println("❌ Account not found!");
                    }
                    break;

                case 6:
                    System.out.print("From Account Number: ");
                    int fromAcc = sc.nextInt();
                    System.out.print("To Account Number: ");
                    int toAcc = sc.nextInt();
                    System.out.print("Amount to transfer: ₹");
                    double transAmount = sc.nextDouble();
                    bank.transfer(fromAcc, toAcc, transAmount);
                    break;

                case 7:
                    bank.viewAllAccounts();
                    break;

                case 8:
                    bank.showTotalBalance();
                    System.out.println("Total Accounts: " + bank.getTotalAccounts());
                    break;

                case 9:
                    System.out.println("👋 Thank you for banking with us!");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}