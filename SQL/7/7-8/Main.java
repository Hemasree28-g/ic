class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // Create Department Objects
        Department d1 = new Department(1, "Development");
        Department d2 = new Department(2, "Testing");
        Department d3 = new Department(3, "Management");

        // Create Employee Objects
        Employee e1 = new Developer(
            101, "Ravi", 50000, d1
        );

        Employee e2 = new Tester(
            102, "Priya", 40000, d2
        );

        Employee e3 = new Manager(
            103, "Krishna", 80000, d3
        );

        Employee e4 = new Developer(
            104, "Arun", 60000, d1
        );

        // Insert Employees
        System.out.println("===== ADD EMPLOYEES =====");

        dao.addEmployee(e1);
        dao.addEmployee(e2);
        dao.addEmployee(e3);
        dao.addEmployee(e4);

        // Display All Employees
        System.out.println("\n===== ALL EMPLOYEES =====");

        dao.displayEmployees();

        // Search Employee
        System.out.println("\n===== SEARCH EMPLOYEE =====");

        dao.searchEmployee(101);

        // Display Employees Department-Wise
        System.out.println("\n===== DEPARTMENT-WISE EMPLOYEES =====");

        dao.displayEmployeesByDepartment();

        // Display Employee Names With Department Names
        System.out.println("\n===== EMPLOYEE AND DEPARTMENT NAMES =====");

        dao.displayEmployeeDepartment();

        // Calculate Bonuses Using Polymorphism
        System.out.println("\n===== EMPLOYEE BONUS DETAILS =====");

        Employee[] employees = {e1, e2, e3, e4};

        for (Employee e : employees) {

            System.out.println("Employee Name: " + e.getEmployeeName());

            System.out.println("Employee Type: " + e.getClass().getSimpleName());

            System.out.println("Salary: " + e.getSalary());

            System.out.println("Bonus: " + e.calculateBonus());

            System.out.println("-------------------------");
        }
    }
}