import java.sql.*;
public class Update{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/own";
        String username="root";
        String password = "Admin@123";
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            String query = "INSERT INTO ownpro VALUES (3, 'Priya', 22)";
            Statement st = con.createStatement();
            int rows = st.executeUpdate(query);

            System.out.println(rows + " Record Inserted Successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}