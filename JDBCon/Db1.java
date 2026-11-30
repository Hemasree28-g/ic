import java.sql.Connection;
import java.sql.DriverManager;
public class Db1{
    public static void main(String[] args) {
     String url = "jdbc:mysql://localhost:3306/own";
        String username = "root";
        String password= "Admin@123";
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connection done");
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}