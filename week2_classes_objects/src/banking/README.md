# Banking Application (Activity 3)

A simple Java application that manages bank accounts, built for the OOP classwork in the `banking` package.

## Files

| File | Purpose |
| --- | --- |
| `BankAccount.java` | The `BankAccount` class: private attributes, constructors, getters, setters, `deposit()`, `withdraw()` and `displayAccountDetails()` |
| `Main.java` | Creates two accounts and tests constructors, getters, setters, transactions and invalid input |

## Business rules enforced

- Account number cannot be empty.
- Account holder cannot be empty.
- Account type must be Savings or Current.
- Initial balance cannot be negative.
- Deposits must be positive.
- Withdrawals must be positive.
- Withdrawals cannot exceed the available balance.

## How to run

From the folder that contains the `banking` package:

```
javac banking/*.java
java banking.Main
```

---

## Discussion Questions

### 1. Why should balance be private?

If `balance` were public, any part of the program could write `account.balance = 1000000;` and change the money in the account without any checks. Making it private means the balance can only change through the class's own methods (`deposit()` and `withdraw()`), which check the business rules first. The class keeps control of its own data.

### 2. Why should we not provide a `setBalance()` method?

A `setBalance()` method would let outside code replace the balance with any number, including a negative one, which bypasses the deposit and withdrawal rules. In real banking, a balance isn't edited directly. It changes only as the result of transactions. Providing only `deposit()` and `withdraw()` means every change to the balance is a valid, rule-checked transaction.

### 3. What is the difference between a constructor and a setter?

- A **constructor** runs once, when the object is created with `new`. It sets up the object's initial state. It has the same name as the class and no return type.
- A **setter** can be called any number of times after the object exists, to change one attribute. It has a return type (usually `void`) and a name like `setAccountHolder()`.

Both can validate their input. In this project the constructor reuses the setters so the validation rules are written only once.

### 4. Why might we have more than one constructor?

Different situations need different ways to create an object. This is called constructor overloading. Here:

- The **default constructor** creates an account with safe placeholder values, to be filled in later with setters.
- The **parameterised constructor** creates a fully set up account in one step, when all the details are known at the time of creation.

Having both gives flexibility without forcing every caller to use the same approach.

### 5. Can two accounts have the same account holder but different account numbers?

Yes. A person can own several accounts, for example a Savings account and a Current account. The account holder is just a name, and it can repeat across objects. The **account number** is what must be unique, because it identifies each account. (This program does not currently check uniqueness across accounts. A larger system would keep a collection of accounts and reject a duplicate number.)

### 6. How does encapsulation protect the bank account?

Encapsulation means keeping the data private and exposing it only through controlled public methods. For `BankAccount` this means:

- The attributes are `private`, so outside code cannot change them directly.
- The setters and constructors validate input, so an account cannot hold an empty number, an empty holder name, or a negative starting balance.
- The balance can only change through `deposit()` and `withdraw()`, which reject invalid amounts and overdrafts.

As a result, an account object is always in a valid state, and the rules are enforced in one place, inside the class, instead of relying on every piece of calling code to remember them.
