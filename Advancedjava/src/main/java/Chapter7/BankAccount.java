package Chapter7;

enum AccountType {
    DEBIT, SAVINGS,
    CREDIT, LOAN,
    CHEQUE
}

public class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private AccountType accountType;
    private double balance;

    // Constructor
    public BankAccount(String accNum, String accHolder, AccountType accType, double bal) {
        this.accountHolder = accHolder;
        this.accountType = accType;
        this.accountNumber = "ME-" + accNum;
        this.balance = bal;
    }

    // Setters
    public void setBalance(double bal) {
        this.balance = bal;
    }

    public void setAccountHolder(String accHolder) {
        this.accountHolder = accHolder;
    }

    public void setAccountType(AccountType accType) {
        this.accountType = accType;
    }

    // 1. Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // 2. Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // 3. Transfer method
    public void transfer(BankAccount targetAccount, double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.withdraw(amount);
            targetAccount.deposit(amount);
            System.out.println("Transferred: " + amount + " to " + targetAccount.getAccountHolder());
        } else {
            System.out.println("Transfer failed. Check balance or amount.");
        }
    }

    // Getters
    public double getBalance() {
        return this.balance;
    }

    public String getAccountHolder() {
        return this.accountHolder;
    }

    public AccountType getAccountType() {
        return this.accountType;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Account Holder: " + this.accountHolder +
                " | Account Type: " + this.accountType +
                " | Account Number: " + this.accountNumber);
        System.out.println("Balance: " + this.balance);
    }
}
