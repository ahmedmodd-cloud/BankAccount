public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("Elisha Benson", "12345", 500.0);

        account1.printAccountDetails();

        // Deposit & Withdrawal tests
        account1.deposit(200);
        account1.withdraw(100);

        // Invalid withdrawal (exceeds limit)
        account1.withdraw(1500);

        // Overdraft test
        account1.withdraw(700);

        account1.printAccountDetails();

        // FOR loop demonstration
        for (int i = 1; i <= 3; i++) {
            account1.deposit(50 * i);
            account1.withdraw(20 * i);
        }

        // WHILE loop: deposit until balance reaches 1000
        while (account1.getBalance() < 1000) {
            account1.deposit(50);
        }

        // DO-WHILE loop: withdraw until balance < 500
        do {
            account1.withdraw(100);
        } while (account1.getBalance() >= 500);

        // Freeze account
        account1.freezeAccount();

        // Try deposit after freezing
        account1.deposit(100);

        account1.printAccountDetails();

        // Accessing protected variable (allowed in same package)
        System.out.println("Accessing account status from Main: " + account1.accountStatus);
    }
}
