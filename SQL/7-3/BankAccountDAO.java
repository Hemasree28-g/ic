
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankAccountDAO {

    public void insertAccount(BankAccount b, String accountType) {

        try {

            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, b.getAccountId());
            ps.setString(2, b.getCustomerName());
            ps.setString(3, accountType);
            ps.setDouble(4, b.getBalance());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Account Created Successfully");
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void searchAccount(int accountId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM bank_accounts WHERE accountId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("\nAccount Details");
                System.out.println("Account ID: " + rs.getInt("accountId"));
                System.out.println("Customer Name: " + rs.getString("customerName"));
                System.out.println("Account Type: " + rs.getString("accountType"));
                System.out.println("Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println("Account Not Found");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void deposit(int accountId, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Amount Deposited Successfully");
            } else {
                System.out.println("Account Not Found");
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void withdraw(int accountId, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE bank_accounts SET balance = balance - ? WHERE accountId = ? AND balance >= ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.setDouble(3, amount);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Amount Withdrawn Successfully");
            } else {
                System.out.println("Insufficient Balance or Account Not Found");
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}