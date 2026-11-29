
public class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountId, String customerName, double balance) {

        super(accountId, customerName, balance);
    }

    // Method Overriding
    @Override
    public double calculateInterest() {

        return getBalance() * 5 / 100;
    }
}