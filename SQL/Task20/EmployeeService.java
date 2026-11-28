import java.sql.*;
public class EmployeeService {
    EmployeeDAO dao = new EmployeeDAO();
    public boolean addEmployee(Employee e) throws SQLException {
        return dao.addEmployee(e);
    }
    public void viewAllEmployees() throws SQLException {
        dao.viewAllEmployees();}
    public void searchEmployee(int id) throws SQLException {
        dao.searchEmployee(id);
    }
    public boolean updateEmployee(int id, String name,
                                  String email, String phone,
                                  String department) throws SQLException {

        return dao.updateEmployee(id, name, email, phone, department);
    }

    public boolean updateSalary(int id, double salary) throws SQLException {
        return dao.updateSalary(id, salary);
    }

    public boolean deleteEmployee(int id) throws SQLException {
        return dao.deleteEmployee(id);
    }

    public void displayByDepartment(String department) throws SQLException {
        dao.displayByDepartment(department);
    }

    public void highestPaidEmployee() throws SQLException {
        dao.highestPaidEmployee();
    }

    public void averageSalary() throws SQLException {
        dao.averageSalary();
    }
}