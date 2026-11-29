
public class Main {

    public static void main(String[] args) {
        BankAccountDAO dao = new BankAccountDAO();
        SavingsAccount s1 = new SavingsAccount(101, "Ravi", 10000);
        CurrentAccount c1 = new CurrentAccount(102, "Priya", 20000);
        System.out.println("Savings Account Interest: " + s1.calculateInterest());
        System.out.println("Current Account Interest: " + c1.calculateInterest());
        dao.insertAccount(s1, "Savings");
        dao.insertAccount(c1, "Current");
        dao.searchAccount(101);
        dao.deposit(101, 5000);
        dao.withdraw(102, 3000);
        System.out.println("\nAfter Transactions");
        dao.searchAccount(101);
        dao.searchAccount(102);
    }
}