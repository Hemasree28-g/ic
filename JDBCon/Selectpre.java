import java.sql.*;
import java.util.Scanner;

public class Selectpre{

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

            String query = "SELECT * FROM det id =?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
           ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
            }
            rs.close();
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

