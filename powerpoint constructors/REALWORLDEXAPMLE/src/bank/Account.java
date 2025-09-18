package bank;

public class Account {
    protected String accountNumber;
    protected String holderName;

    // Constructor
    public Account(String accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        System.out.println("Account constructor called: " + accountNumber + ", " + holderName);
    }

    public void showAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
    }
}
