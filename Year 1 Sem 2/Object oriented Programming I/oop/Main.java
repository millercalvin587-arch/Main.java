public class Main {
    public static void main(String[] args) {
        // Creating objects with both constructors
        BankAccount acc1 = new BankAccount("ACC001", "Jane Wanjiku", "Savings", 5000);
        BankAccount acc2 = new BankAccount("ACC002", "Brian Otieno", "Current", 12000);
        BankAccount acc3 = new BankAccount();

        // Getters
        System.out.println(acc1.getAccountHolder() + " has account " + acc1.getAccountNumber());
        System.out.println(acc2.getAccountHolder() + "'s balance: KES " + acc2.getBalance());

        // Setters
        acc3.setAccountHolder("Amina Hassan");
        acc3.setAccountType("Current");
        acc1.setAccountType("Current");

        // Deposits and withdrawals
        acc1.deposit(2000);
        acc2.withdraw(3000);
        acc3.deposit(1500);

        // Invalid transactions
        try {
            acc1.deposit(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            acc2.withdraw(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            acc3.withdraw(100000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new BankAccount("", "Peter Mwangi", "Savings", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new BankAccount("ACC004", "", "Savings", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new BankAccount("ACC005", "Peter Mwangi", "Savings", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
        acc3.displayAccountDetails();
    }
}
    

