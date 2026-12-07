import java.util.Scanner;
public class Atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double balance, withdraw;
        double minimumBalance = 1000;

        System.out.println("Enter account balance:");
        balance = sc.nextDouble();

        System.out.println("Enter withdrawal amount:");
        withdraw = sc.nextDouble();

        if (withdraw <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (withdraw > balance) {
            System.out.println("Insufficient balance!");
        }
        else if (balance - withdraw < minimumBalance) {
            System.out.println("Minimum balance of ₹1000 must be maintained!");
        }
        else {
            balance = balance - withdraw;
            System.out.println("Withdrawal Amount:" + withdraw);
            System.out.println("Remaining Balance:" + balance);
            System.out.println("Transaction Successful!");
        }

        sc.close();
    }
}
