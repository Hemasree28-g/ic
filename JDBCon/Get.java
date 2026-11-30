import java.sql.*;
public class Get {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/own";
        String username="root";
        String password = "Admin@123";
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("connection done");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("Select * from ownpro");
            while(rs.next()){
                int age = rs.getInt("age");
                int phone = rs.getInt("phone");
                System.out.println(age + " " +phone);
                con.close();
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
