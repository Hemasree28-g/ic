import java.util.ArrayList;
class Employee {
    private int employeeId;
    private String employeeName;
    private String department;
    Employee(int employeeId, String employeeName, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }
    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
    }
}
class Team {

    private String teamName;
    private ArrayList<Employee> employees;

    Team(String teamName) {
        this.teamName = teamName;
        employees = new ArrayList<>();
    }
    void addEmployee(Employee employee) {

        for (Employee e : employees) {

            if (e.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println("Employee already exists in team!");
                return;
            }
        }

        employees.add(employee);
        System.out.println(employee.getEmployeeName() + " added to team.");
    }
    ArrayList<Employee> getEmployees() {
        return employees;
    }
    void displayTeam() {

        System.out.println("\nTeam Name: " + teamName);

        for (Employee e : employees) {
            e.displayEmployee();
            System.out.println("-------------------");
        }
    }
}
class Project {

    private int projectId;
    private String projectName;
    private int duration;
    private String status;

    private ArrayList<Employee> teamMembers;

    Project(int projectId, String projectName, int duration, String status) {

        this.projectId = projectId;
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;

        teamMembers = new ArrayList<>();
    }
    void allocateEmployee(Employee employee) {

        for (Employee e : teamMembers) {

            if (e.getEmployeeId() == employee.getEmployeeId()) {

                System.out.println(
                    employee.getEmployeeName() +
                    " is already allocated to this project!"
                );

                return;
            }
        }

        teamMembers.add(employee);

        System.out.println(
            employee.getEmployeeName() +
            " allocated to project successfully."
        );
    }
    void displayProjectReport() {

        System.out.println("\n========== PROJECT REPORT ==========");

        System.out.println("Project ID: " + projectId);
        System.out.println("Project Name: " + projectName);
        System.out.println("Duration: " + duration + " Months");
        System.out.println("Status: " + status);

        System.out.println("\nAllocated Employees:");

        if (teamMembers.isEmpty()) {
            System.out.println("No employees allocated.");
        } else {

            for (Employee e : teamMembers) {

                System.out.println(
                    "ID: " + e.getEmployeeId() +
                    " | Name: " + e.getEmployeeName() +
                    " | Department: " + e.getDepartment()
                );
            }
        }

        System.out.println("Total Employees: " + teamMembers.size());

        System.out.println("====================================");
    }
}


// ProjectManager Class
// Inherits Employee
class ProjectManager extends Employee {

    private ArrayList<Project> projects;

    // Constructor
    ProjectManager(int employeeId, String employeeName, String department) {

        super(employeeId, employeeName, department);

        projects = new ArrayList<>();
    }

    // Add Project
    void addProject(Project project) {

        projects.add(project);

        System.out.println("Project added successfully.");
    }

    // Allocate Employee to Project
    void allocateEmployee(Project project, Employee employee) {

        if (projects.contains(project)) {

            project.allocateEmployee(employee);

        } else {

            System.out.println("Project not managed by this manager!");
        }
    }

    // Display All Project Reports
    void displayAllProjects() {

        System.out.println("\nPROJECT MANAGER DETAILS");

        displayEmployee();

        for (Project p : projects) {

            p.displayProjectReport();
        }
    }
}


// Main Class
public class Emplo {

    public static void main(String[] args) {

        // Creating Employees
        Employee e1 = new Employee(101, "Hema", "Development");

        Employee e2 = new Employee(102, "Ravi", "Testing");

        Employee e3 = new Employee(103, "Priya", "Development");

        Employee e4 = new Employee(104, "Kiran", "Database");

        // Creating Team
        Team team1 = new Team("Java Development Team");

        team1.addEmployee(e1);
        team1.addEmployee(e2);
        team1.addEmployee(e3);
        team1.addEmployee(e4);

        // Display Team
        team1.displayTeam();

        // Creating Projects
        Project p1 = new Project(
                201, "Bank Management System", 6, "In Progress"
        );

        Project p2 = new Project(
                202, "Hospital Management System", 4, "Pending"
        );

        // Creating Project Manager
        ProjectManager manager = new ProjectManager(
                501, "Arun", "Management"
        );

        // Assign Projects to Manager
        manager.addProject(p1);
        manager.addProject(p2);

        // Allocate Employees to Project 1
        System.out.println("\n--- Project 1 Allocation ---");

        manager.allocateEmployee(p1, e1);
        manager.allocateEmployee(p1, e2);
        manager.allocateEmployee(p1, e3);

        // Duplicate Allocation
        manager.allocateEmployee(p1, e1);

        // Allocate Employees to Project 2
        System.out.println("\n--- Project 2 Allocation ---");

        manager.allocateEmployee(p2, e3);
        manager.allocateEmployee(p2, e4);

        // Display All Project Reports
        manager.displayAllProjects();
    }
}