import java.sql.*;
import java.util.HashMap;
import java.util.Map;

class EmployeeDAO {

    HashMap<Integer, Employee> employeeMap = new HashMap<>();

    // 1. Retrieve Employees From MySQL

    public void retrieveEmployees() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employees";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            employeeMap.clear();

            while (rs.next()) {

                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                employeeMap.put(e.getEmployeeId(), e);
            }

            System.out.println("Employees retrieved successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 2. Display All Employees Using entrySet()

    public void displayEmployees() {

        System.out.println("\n========== ALL EMPLOYEES ==========");

        for (Map.Entry<Integer, Employee> entry : employeeMap.entrySet()) {

            System.out.println("Key: " + entry.getKey());

            Employee e = entry.getValue();

            e.displayEmployee();
        }
    }

    // 3. Search Employee Using get()

    public void searchEmployee(int employeeId) {

        Employee e = employeeMap.get(employeeId);

        if (e != null) {

            System.out.println("\nEmployee Found");

            e.displayEmployee();

        } else {

            System.out.println("Employee Not Found");
        }
    }

    // 4. Check Employee ID Using containsKey()

    public void checkEmployee(int employeeId) {

        if (employeeMap.containsKey(employeeId)) {

            System.out.println("Employee ID " + employeeId + " Exists");

        } else {

            System.out.println("Employee ID " + employeeId + " Does Not Exist");
        }
    }

    // 5. Update Salary In MySQL And HashMap

    public void updateSalary(int employeeId, double salary) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, employeeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Employee e = employeeMap.get(employeeId);

                if (e != null) {

                    e.setSalary(salary);
                }

                System.out.println("Employee salary updated successfully");

            } else {

                System.out.println("Employee Not Found in Database");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 6. Remove Employee Using remove()

    public void removeEmployee(int employeeId) {

        Employee e = employeeMap.remove(employeeId);

        if (e != null) {

            System.out.println("Employee removed from HashMap successfully");

        } else {

            System.out.println("Employee Not Found in HashMap");
        }
    }

    // 7. Display Employees By Department

    public void displayByDepartment(String department) {

        boolean found = false;

        System.out.println("\nEmployees in " + department + " Department");

        for (Map.Entry<Integer, Employee> entry : employeeMap.entrySet()) {

            Employee e = entry.getValue();

            if (e.getDepartment().equalsIgnoreCase(department)) {

                e.displayEmployee();

                found = true;
            }
        }

        if (!found) {

            System.out.println("No Employees Found in This Department");
        }
    }

    // 8. Display Total Employees

    public void displayTotalEmployees() {

        System.out.println("\nTotal Employees: " + employeeMap.size());
    }
}