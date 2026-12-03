import java.sql.*;

public  class Update{
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/students";
        String username="root";
        String password="Admin@123";
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("connected....");
            Statement st = con.createStatement();
            String query = "UPDATE  students SET age=20 WHERE name='hema'";
            int row = st.executeUpdate(query);
            System.out.println(query);
            con.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}