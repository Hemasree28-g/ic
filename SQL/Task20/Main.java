import java.util.Scanner;
import java.sql.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        int choice = 0;

        while (choice != 10) {

            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");

            System.out.print("Enter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = Double.parseDouble(sc.nextLine());

                        Employee e = new Employee(
                            id, name, email, phone, department, salary
                        );

                        if (service.addEmployee(e)) {
                            System.out.println("Employee Added Successfully.");
                        } else {
                            System.out.println("Employee Not Added.");
                        }
                        break;

                    case 2:
                        service.viewAllEmployees();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        service.searchEmployee(id);
                        break;

                    case 4:
                        System.out.print("Enter Employee ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        name = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        email = sc.nextLine();

                        System.out.print("Enter New Phone: ");
                        phone = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        department = sc.nextLine();

                        if (service.updateEmployee(
                            id, name, email, phone, department
                        )) {
                            System.out.println("Employee Details Updated Successfully.");
                        } else {
                            System.out.println("Employee Not Found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Employee ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Salary: ");
                        salary = Double.parseDouble(sc.nextLine());

                        if (service.updateSalary(id, salary)) {
                            System.out.println("Salary Updated Successfully.");
                        } else {
                            System.out.println("Employee Not Found.");
                        }
                        break;

                    case 6:
                        System.out.print("Enter Employee ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        if (service.deleteEmployee(id)) {
                            System.out.println("Employee Deleted Successfully.");
                        } else {
                            System.out.println("Employee Not Found.");
                        }
                        break;

                    case 7:
                        System.out.print("Enter Department: ");
                        department = sc.nextLine();

                        service.displayByDepartment(department);
                        break;

                    case 8:
                        service.highestPaidEmployee();
                        break;

                    case 9:
                        service.averageSalary();
                        break;

                    case 10:
                        System.out.println("Thank You! Exiting...");
                        break;

                    default:
                        System.out.println("Invalid Choice. Please Try Again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please Enter Correct Values.");

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}