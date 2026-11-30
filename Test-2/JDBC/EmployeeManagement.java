import java.sql.*;
import java.util.Scanner;
public class EmployeeManagement {
    public static void insertEmployee() {

    try {

        Connection con = DBConnection.getConnection();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, designation);
        ps.setString(4, department);
        ps.setDouble(5, salary);
        int rows = ps.executeUpdate();
        System.out.println(rows + " Employee Inserted Successfully");
        con.close();
    } catch (Exception e) {
        System.out.println(e);
    }
}
}