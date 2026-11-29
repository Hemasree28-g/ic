import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    public void insertEmployee(Employee e) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee Inserted Successfully");
            }
            ps.close();
            con.close();
        } catch (Exception e1) {
            System.out.println(e1);
        }
    }
    public void searchEmployee(int employeeId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM employees WHERE employeeId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, employeeId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("\nEmployee Details");
                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Employee Name: " + rs.getString("employeeName"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
            } else {
                System.out.println("Employee Not Found");
            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void updateSalary(int employeeId, double newSalary) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE employees SET salary = ? WHERE employeeId = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Salary Updated Successfully");
            } else {
                System.out.println("Employee Not Found");
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void updateSalary(int employeeId, double percentage, boolean isPercentage) {
        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, percentage);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println(percentage + "% Salary Incremented Successfully");
            } else {
                System.out.println("Employee Not Found");
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}