package customer;

import bank.*;

public class BankApp {
    public static void main(String[] args) {
        // Create object of SavingsAccount
        SavingsAccount sa = new SavingsAccount("ACC12345", "John Doe", 5000.0);

        // Show account details
        sa.showAccountDetails();
    }
}
