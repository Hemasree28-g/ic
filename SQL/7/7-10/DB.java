import java.sql.Connection;
import java.sql.DriverManager;

class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/vehicle_rental",
                "root",
                "root"
            );

        } catch (Exception e) {

            System.out.println(e);
        }

        return con;
    }
}