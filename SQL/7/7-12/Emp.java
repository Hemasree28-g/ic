class Employee {

    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;

    Employee(int employeeId, String employeeName,
             String department, double salary) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    // Getters

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // Setter

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Display Employee Details

    public void displayEmployee() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("-------------------------");
    }
}