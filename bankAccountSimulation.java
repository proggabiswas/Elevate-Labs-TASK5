import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Class to store each transaction
class Transaction {
    private String type;
    private double amount;
    private double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        return type + ": ₹" + amount + " | Balance after: ₹" + balanceAfter;
    }
}

// BankAccount class
class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private double balance;
    private List<Transaction> transactionHistory = new ArrayList<>();

    public BankAccount(String accountHolder, String accountNumber, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        transactionHistory.add(new Transaction("Account Created", initialBalance, balance));
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(new Transaction("Deposit", amount, balance));
            System.out.println("Deposited ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add(new Transaction("Withdrawal", amount, balance));
            System.out.println("Withdrawn ₹" + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void displayAccountInfo() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Holder: " + accountHolder);
        System.out.println("Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
    }

    public void displayTransactionHistory() {
        System.out.println("\n--- Transaction History for " + accountNumber + " ---");
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
    }
}

// Main class for bank simulation
public class bankAccountSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<BankAccount> accounts = new ArrayList<>();
        BankAccount currentAccount = null;

        while (true) {
            System.out.println("\n=== BANK SYSTEM MENU ===");
            System.out.println("1. Create Account");
            System.out.println("2. Switch Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. View Account Info");
            System.out.println("7. View Transaction History");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter account number: ");
                    String accNo = sc.nextLine();
                    System.out.print("Enter initial balance: ₹");
                    double bal = sc.nextDouble();
                    sc.nextLine();
                    BankAccount newAccount = new BankAccount(name, accNo, bal);
                    accounts.add(newAccount);
                    currentAccount = newAccount;
                    System.out.println("Account created and switched to this account.");
                    break;

                case 2:
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts exist.");
                        break;
                    }
                    System.out.print("Enter account number to switch: ");
                    String switchAccNo = sc.nextLine();
                    boolean found = false;
                    for (BankAccount acc : accounts) {
                        if (acc.getAccountNumber().equals(switchAccNo)) {
                            currentAccount = acc;
                            System.out.println("Switched to account: " + switchAccNo);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Account not found.");
                    }
                    break;

                case 3:
                    if (currentAccount == null) {
                        System.out.println("No account selected.");
                        break;
                    }
                    System.out.print("Enter deposit amount: ₹");
                    currentAccount.deposit(sc.nextDouble());
                    break;

                case 4:
                    if (currentAccount == null) {
                        System.out.println("No account selected.");
                        break;
                    }
                    System.out.print("Enter withdrawal amount: ₹");
                    currentAccount.withdraw(sc.nextDouble());
                    break;

                case 5:
                    if (currentAccount == null) {
                        System.out.println("No account selected.");
                        break;
                    }
                    System.out.println("Current Balance: ₹" + currentAccount.getBalance());
                    break;

                case 6:
                    if (currentAccount == null) {
                        System.out.println("No account selected.");
                        break;
                    }
                    currentAccount.displayAccountInfo();
                    break;

                case 7:
                    if (currentAccount == null) {
                        System.out.println("No account selected.");
                        break;
                    }
                    currentAccount.displayTransactionHistory();
                    break;

                case 8:
                    System.out.println("Thank you for banking with us!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
