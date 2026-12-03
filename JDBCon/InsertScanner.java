import java.sql.*;
import java.util.Scanner;

public class InsertScanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/students";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connected successfully!");

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            String query = "INSERT INTO det66 VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);

            int row = ps.executeUpdate();

            System.out.println(row + " Record Inserted Successfully!");

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}