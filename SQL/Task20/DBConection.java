import java.sql.*;
public class DBConection {
    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/college_datab";
        String username = "root";
        String password = "sneha955";

        return DriverManager.getConnection(url, username, password);
    }
}