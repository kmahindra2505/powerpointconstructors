package customer;

import bank.Account;

public class SavingsAccount extends Account {
    private double balance;

    // Constructor with super()
    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName); // call parent constructor
        this.balance = balance;
        System.out.println("SavingsAccount constructor called: Balance = " + balance);
    }

    public void showAccountDetails() {
        super.showAccountDetails(); // reuse parent method
        System.out.println("Balance: " + balance);
    }
}
