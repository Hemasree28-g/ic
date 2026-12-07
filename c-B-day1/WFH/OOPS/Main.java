import java.util.Scanner;

class ATM {
    private long accountNumber;
    private int pin;
    private double balance;
    ATM(long accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }
    boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }
    void withdraw(int enteredPin, double amount) {

        if (!verifyPin(enteredPin)) {
            System.out.println("Invalid PIN!");
        } 
        else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } 
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } 
        else {
            balance = balance - amount;
            System.out.println("Please collect your cash.");
            System.out.println("Withdrawn Amount: " + amount);
        }
    }
    void balanceEnquiry(int enteredPin) {

        if (verifyPin(enteredPin)) {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: " + balance);
        } 
        else {
            System.out.println("Invalid PIN!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM(123456789, 1234, 10000);

        System.out.println("===== ATM MACHINE =====");

        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (atm.verifyPin(enteredPin)) {

            System.out.println("\n1. Cash Withdrawal");
            System.out.println("2. Balance Enquiry");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter withdrawal amount: ");
                    double amount = sc.nextDouble();

                    atm.withdraw(enteredPin, amount);
                    break;

                case 2:
                    atm.balanceEnquiry(enteredPin);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } else {
            System.out.println("Incorrect PIN! Access Denied.");
        }

        sc.close();
    }
}