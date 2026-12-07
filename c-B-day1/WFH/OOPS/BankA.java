class BankAccount {
    long accountNumber;
    String accountHolderName;
    double balance;
    BankAccount(long accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Available Balance: " + balance);
        System.out.println("-----------------------------");
    }
}

public class BankA{
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(101, "Hema", 10000);
        BankAccount account2 = new BankAccount(102, "Ravi", 20000);

        System.out.println("Account 1 Details:");
        account1.displayBalance();

        account1.deposit(5000);
        account1.withdraw(3000);
        account1.displayBalance();
        System.out.println("Account 2 Details:");
        account2.displayBalance();

        account2.deposit(2000);
        account2.withdraw(25000);
        account2.displayBalance();
    }
}