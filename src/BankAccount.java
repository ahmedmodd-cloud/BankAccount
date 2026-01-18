public class BankAccount {

    // Instance variables (Encapsulation)
    private String accountHolder;
    private double balance;
    private String accountNumber;

    // Protected variable (Access Specifier Challenge)
    protected String accountStatus;

    // Constants
    private static final double WITHDRAWAL_LIMIT = 1000.0;
    private static final double OVERDRAFT_FEE = 10.0;

    // Constructor
    public BankAccount(String accountHolder, String accountNumber, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
        this.accountStatus = "Active";
    }

    // Getter methods
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0 && accountStatus.equals("Active")) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Deposit failed. Account may be frozen or amount invalid.");
        }
    }

    // Withdraw method with limit and overdraft fee
    public void withdraw(double amount) {

        if (!accountStatus.equals("Active")) {
            System.out.println("Account is frozen. Withdrawal not allowed.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > WITHDRAWAL_LIMIT) {
            System.out.println("Withdrawal limit exceeded. Max allowed is $1000.");
        } else {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);

            // Overdraft check
            if (balance < 0) {
                balance -= OVERDRAFT_FEE;
                System.out.println("Overdraft fee applied: $10");
            }
        }
    }

    // Freeze account method
    public void freezeAccount() {
        accountStatus = "Frozen";
        System.out.println("Account has been frozen.");
    }

    // Print account details
    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Status: " + accountStatus);
        System.out.println("Current Balance: $" + balance);
        System.out.println("---------------------------");
    }
}
