import java.sql.*;
public class Insert {
    public static void main(String[] args) {
        String url ="jdbc:mysql://localhost:3306/students";
        String username="root";
        String password= "Admin@123";
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("connected........");
            Statement st = con.createStatement();
            String query = "Insert INTO students VALUES(65,'hema',19)";
            int row = st.executeUpdate(query);
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
