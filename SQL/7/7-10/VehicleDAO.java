import java.sql.*;

class VehicleDAO {

    // 1. Insert Vehicle
    public void insertVehicle(Vehicle v) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, v.vehicleId);
            ps.setString(2, v.vehicleName);
            ps.setString(3, v.vehicleType);
            ps.setDouble(4, v.rentPerDay);
            ps.setString(5, v.availability);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle inserted successfully");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 2. Display Available Vehicles
    public void displayAvailableVehicles() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM vehicles WHERE availability = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Available");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("\nVehicle ID: " + rs.getInt("vehicleId"));
                System.out.println("Vehicle Name: " + rs.getString("vehicleName"));
                System.out.println("Vehicle Type: " + rs.getString("vehicleType"));
                System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
                System.out.println("Availability: " + rs.getString("availability"));
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 3. Search Vehicle By ID
    public void searchVehicle(int vehicleId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, vehicleId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nVehicle Found");

                System.out.println("Vehicle ID: " + rs.getInt("vehicleId"));
                System.out.println("Vehicle Name: " + rs.getString("vehicleName"));
                System.out.println("Vehicle Type: " + rs.getString("vehicleType"));
                System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
                System.out.println("Availability: " + rs.getString("availability"));

            } else {

                System.out.println("Vehicle Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 4. Update Vehicle Availability
    public void updateAvailability(int vehicleId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE vehicles SET availability = ? WHERE vehicleId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Rented");
            ps.setInt(2, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Vehicle rented successfully");

            } else {

                System.out.println("Vehicle Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 5. Delete Vehicle
    public void deleteVehicle(int vehicleId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM vehicles WHERE vehicleId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Vehicle deleted successfully");

            } else {

                System.out.println("Vehicle Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}