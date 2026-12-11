package banking;
public class Main {

    public static void main(String[] args) {

        // Creating the first bank account using the parameterised constructor
        BankAccount account1 = new BankAccount(
            "ACC001", "John Kamau", "Savings", 10000
        );

        // Creating the second bank account using the default constructor
        BankAccount account2 = new BankAccount();

        // Modifying the second account using setters
        account2.setaccountNumber("ACC002");
        account2.setaccountHolder("Mary Wanjiku");
        account2.setaccountType("Current");

        // Displaying account information using getters
        System.out.println("===== ACCOUNT 1 =====");
        System.out.println("Account Number: " + account1.getaccountNumber());
        System.out.println("Account Holder: " + account1.getaccountHolder());
        System.out.println("Account Type: " + account1.getaccountType());
        System.out.println("Balance: KES " + account1.getBalance());

        // Displaying account 2 details
        System.out.println("\n===== ACCOUNT 2 =====");
        account2.displayAccountDetails();

        // Depositing money into account 1
        System.out.println("\n===== DEPOSIT TRANSACTIONS =====");
        account1.deposit(5000);

        // Withdrawing money from account 1
        System.out.println("\n===== WITHDRAWAL TRANSACTIONS =====");
        account1.withdraw(2000);

        // Testing invalid transactions
        System.out.println("\n===== INVALID TRANSACTIONS =====");
        account1.deposit(-1000);
        account1.withdraw(-500);
        account1.withdraw(50000);

        // Displaying updated account balances
        System.out.println("\n===== UPDATED ACCOUNT DETAILS =====");
        account1.displayAccountDetails();
        account2.displayAccountDetails();

    }
}

    

