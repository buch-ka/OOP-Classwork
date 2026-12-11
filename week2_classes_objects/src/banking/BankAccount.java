package banking;

    public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;


// Default constructor
public BankAccount() {
    accountNumber = "Not assigned";
    accountHolder = "Unknown";
    accountType = "Savings";
    balance = 0.0;
}

// Parameterised constructor
public BankAccount(String accountNumber, String accountHolder,
                   String accountType, double balance) {

    setaccountNumber(accountNumber);
    setaccountHolder(accountHolder);
    setaccountType(accountType);

    if (balance >= 0) {
        this.balance = balance;
    } else {
        this.balance = 0.0;
        System.out.println("Invalid initial balance. Balance set to zero.");
    }
}

// Setters
public void setaccountNumber(String accountNumber) {
    if (accountNumber != null && !accountNumber.trim().isEmpty()) {
        this.accountNumber = accountNumber;
    } else {
        System.out.println("Invalid account number.");
    }
}

public void setaccountHolder(String accountHolder) {
    if (accountHolder != null && !accountHolder.trim().isEmpty()) {
        this.accountHolder = accountHolder;
    } else {
        System.out.println("Invalid account holder.");
    }
}

public void setaccountType(String accountType) {
    if (accountType != null &&
        (accountType.equalsIgnoreCase("Savings") ||
         accountType.equalsIgnoreCase("Current"))) {

        this.accountType = accountType;
    } else {
        System.out.println("Invalid account type.");
    }
}

// Getters
public String getaccountNumber() {
    return accountNumber;
}

public String getaccountHolder() {
    return accountHolder;
}

public String getaccountType() {
    return accountType;
}

public double getBalance() {
    return balance;
}

// Deposit method
public void deposit(double amount) {

    if (amount > 0) {
        balance = balance + amount;

        System.out.println("Deposit successful.");
    } else {
        System.out.println("Invalid deposit amount.");
    }
}
// Withdraw method
public void withdraw(double amount) {

    if (amount > 0 && amount <= balance) {

        balance = balance - amount;

        System.out.println("Withdrawal successful.");

    } else {
        System.out.println("Invalid withdrawal amount or insufficient balance.");
    }
}

// Display account details
public void displayAccountDetails() {

    System.out.println("Account Number: " + accountNumber);
    System.out.println("Account Holder: " + accountHolder);
    System.out.println("Account Type: " + accountType);
    System.out.println("Account Balance: KES " + balance);

}
}



