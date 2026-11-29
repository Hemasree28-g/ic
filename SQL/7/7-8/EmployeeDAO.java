import java.sql.*;

class EmployeeDAO {

    // 1. Insert Employee
    void addEmployee(Employee e) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setDouble(3, e.getSalary());

            if (e instanceof Developer) {
                ps.setString(4, "Developer");
            }
            else if (e instanceof Tester) {
                ps.setString(4, "Tester");
            }
            else {
                ps.setString(4, "Manager");
            }

            ps.setInt(5, e.getDepartment().getDepartmentId());

            ps.executeUpdate();

            System.out.println("Employee Added Successfully");

            con.close();

        } catch (Exception ex) {

            System.out.println(ex);
        }
    }

    // 2. Display All Employees
    void displayEmployees() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employees";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Employee Name: " + rs.getString("employeeName"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Employee Type: " + rs.getString("employeeType"));
                System.out.println("Department ID: " + rs.getInt("departmentId"));

                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 3. Search Employee By ID
    void searchEmployee(int employeeId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employees WHERE employeeId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Employee Found");

                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Employee Name: " + rs.getString("employeeName"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Employee Type: " + rs.getString("employeeType"));
                System.out.println("Department ID: " + rs.getInt("departmentId"));

            } else {

                System.out.println("Employee Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 4. Display Employees Department-Wise
    void displayEmployeesByDepartment() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "SELECT d.departmentName, e.employeeId, e.employeeName, e.salary, e.employeeType " +
                "FROM employees e " +
                "JOIN departments d ON e.departmentId = d.departmentId " +
                "ORDER BY d.departmentId";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Department: " + rs.getString("departmentName"));
                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Employee Name: " + rs.getString("employeeName"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Employee Type: " + rs.getString("employeeType"));

                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 5. Display Employee Name With Department Name Using JOIN
    void displayEmployeeDepartment() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                "SELECT e.employeeName, d.departmentName " +
                "FROM employees e " +
                "JOIN departments d ON e.departmentId = d.departmentId";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Employee Name: " + rs.getString("employeeName"));
                System.out.println("Department Name: " + rs.getString("departmentName"));

                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}