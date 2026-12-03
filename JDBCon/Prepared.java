import java.sql.*;
public class Prepared {
   
        static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/students";
        String username="root";
        String password="Admin@123";
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("connected....");
            String query ="INSERT INTO det VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1,5);
            ps.setString(2,"hema");
            ps.setInt(3, 23);
            int row = ps.executeUpdate();
            System.out.println(row);
    }
    catch(Exception e){
        System.out.println(e);
    }
}
    }