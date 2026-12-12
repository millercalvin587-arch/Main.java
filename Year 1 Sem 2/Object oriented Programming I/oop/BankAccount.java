public class BankAccount {

    // Used to give default accounts a different number each time
    private static int nextDefaultNumber = 1001;

    private final String accountNumber;   // cannot change once created
    private String accountHolder;
    private String accountType;           // "Savings" or "Current"
    private double balance;

    // 1. Default constructor
    public BankAccount() {
        this.accountNumber = "AUTO-" + nextDefaultNumber++;
        this.accountHolder = "Unknown";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 2. Parameterised constructor
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double initialBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        setAccountHolder(accountHolder);   // reuse the setter's validation
        setAccountType(accountType);
        this.balance = initialBalance;
    }

    // 3. Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // 4. Setters (none for accountNumber or balance)
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        if ("Savings".equalsIgnoreCase(accountType)) {
            this.accountType = "Savings";
        } else if ("Current".equalsIgnoreCase(accountType)) {
            this.accountType = "Current";
        } else {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }
    }

    // 5. Deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
        System.out.printf("Deposited KES %.2f into %s%n", amount, accountNumber);
    }

    // 6. Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds.");
        }
        balance -= amount;
        System.out.printf("Withdrew KES %.2f from %s%n", amount, accountNumber);
    }

    // 7. Display details
    public void displayAccountDetails() {
        System.out.println("-------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Balance        : KES %.2f%n", balance);
        System.out.println("-------------------------------");
    }
}