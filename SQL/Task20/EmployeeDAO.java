import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    public boolean addEmployee(Employee e) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees VALUES (?, ?, ?, ?, ?, ?)"
        );

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setString(3, e.getEmail());
        ps.setString(4, e.getPhone());
        ps.setString(5, e.getDepartment());
        ps.setDouble(6, e.getSalary());

        int result = ps.executeUpdate();

        ps.close();
        con.close();

        return result > 0;
    }
    public void viewAllEmployees() throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM employees"
        );

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println(
                rs.getInt("employee_id") + " " +
                rs.getString("employee_name") + " " +
                rs.getString("email") + " " +
                rs.getString("phone") + " " +
                rs.getString("department") + " " +
                rs.getDouble("salary")
            );
        }

        if (!found) {
            System.out.println("No employees found.");
        }

        rs.close();
        ps.close();
        con.close();
    }

    // 3. Search Employee
    public void searchEmployee(int id) throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM employees WHERE employee_id = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Employee ID: " + rs.getInt("employee_id"));
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Phone: " + rs.getString("phone"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));

        } else {
            System.out.println("Employee not found.");
        }

        rs.close();
        ps.close();
        con.close();
    }
    public boolean updateEmployee(int id, String name,
                                  String email, String phone,
                                  String department) throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET employee_name = ?, email = ?, " +
            "phone = ?, department = ? WHERE employee_id = ?"
        );

        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, phone);
        ps.setString(4, department);
        ps.setInt(5, id);

        int result = ps.executeUpdate();

        ps.close();
        con.close();

        return result > 0;
    }

    public boolean updateSalary(int id, double salary) throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET salary = ? WHERE employee_id = ?"
        );

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        int result = ps.executeUpdate();

        ps.close();
        con.close();

        return result > 0;
    }
    public boolean deleteEmployee(int id) throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM employees WHERE employee_id = ?"
        );

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        ps.close();
        con.close();

        return result > 0;
    }
    public void displayByDepartment(String department) throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM employees WHERE department = ?"
        );

        ps.setString(1, department);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println(
                rs.getInt("employee_id") + " " +
                rs.getString("employee_name") + " " +
                rs.getString("department") + " " +
                rs.getDouble("salary")
            );
        }

        if (!found) {
            System.out.println("No employees found in this department.");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void highestPaidEmployee() throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM employees WHERE salary = " +
            "(SELECT MAX(salary) FROM employees)"
        );

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Highest Paid Employee:");

            System.out.println("ID: " + rs.getInt("employee_id"));
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Salary: " + rs.getDouble("salary"));

        } else {
            System.out.println("No employee records found.");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void averageSalary() throws SQLException {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT AVG(salary) FROM employees"
        );

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Average Salary: " + rs.getDouble(1));
        }

        rs.close();
        ps.close();
        con.close();
    }
}