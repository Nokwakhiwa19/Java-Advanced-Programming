package Chapter7;

public class BankAccountRunner {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("1234567", "Nokwakhiwa", AccountType.DEBIT, 5000);
        BankAccount acc2 = new BankAccount("7654321", "Carol", AccountType.SAVINGS, 3000);

        acc1.displayDetails();
        acc2.displayDetails();

        System.out.println("\n=== Performing Transactions ===");
        acc1.deposit(1000);
        acc1.withdraw(200);
        acc1.transfer(acc2, 500);

        System.out.println("\n=== Account States ===");
        acc1.displayDetails();
        acc2.displayDetails();
    }
}
