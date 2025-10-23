import java.util.*;

class BankAccount {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected List<String> transactionHistory = new ArrayList<>();

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        transactionHistory.add("Account created with balance: " + initialBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: " + amount);
        System.out.println("✅ Successfully deposited " + amount);
    }

    public void withdraw(double amount) {
        try {
            if (amount <= 0)
                throw new IllegalArgumentException("Withdrawal amount must be positive.");
            if (amount > balance)
                throw new IllegalArgumentException("Insufficient funds!");

            balance -= amount;
            transactionHistory.add("Withdrew: " + amount);
            System.out.println("✅ Successfully withdrew " + amount);
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ " + e.getMessage());
        }
    }

    public void viewBalance() {
        System.out.println("💰 Current Balance: " + balance);
    }

    public void viewTransactionHistory() {
        System.out.println("\n📜 Transaction History for " + accountHolder + ":");
        for (String transaction : transactionHistory) {
            System.out.println("- " + transaction);
        }
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance, double interestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        transactionHistory.add("Interest added: " + interest);
        System.out.println("💹 Interest of " + interest + " added.");
    }
}

class Bank {
    private Map<String, BankAccount> accounts = new HashMap<>();

    public void createAccount(BankAccount account) {
        accounts.put(account.accountNumber, account);
        System.out.println("🏦 Account created for " + account.accountHolder);
    }

    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
}
public class BankSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n=== 🏧 BASIC BANKING SYSTEM ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Balance");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Select option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = scanner.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = scanner.nextDouble();
                    System.out.print("Enter Interest Rate: ");
                    double rate = scanner.nextDouble();
                    bank.createAccount(new SavingsAccount(accNo, name, balance, rate));
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = scanner.nextLine();
                    BankAccount acc = bank.getAccount(accNo);
                    if (acc != null) {
                        System.out.print("Enter Deposit Amount: ");
                        double amount = scanner.nextDouble();
                        acc.deposit(amount);
                    } else {
                        System.out.println("⚠️ Account not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = scanner.nextLine();
                    acc = bank.getAccount(accNo);
                    if (acc != null) {
                        System.out.print("Enter Withdrawal Amount: ");
                        double amount = scanner.nextDouble();
                        acc.withdraw(amount);
                    } else {
                        System.out.println("⚠️ Account not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = scanner.nextLine();
                    acc = bank.getAccount(accNo);
                    if (acc != null) acc.viewBalance();
                    else System.out.println("⚠️ Account not found.");
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = scanner.nextLine();
                    acc = bank.getAccount(accNo);
                    if (acc != null) acc.viewTransactionHistory();
                    else System.out.println("⚠️ Account not found.");
                    break;

                case 6:
                    System.out.println("👋 Exiting System. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }
}
