class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;
    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {
    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }
}
public class Main {
    public static void main(String[] args) {

        Developer dev = new Developer();

        dev.employeeId = 101;
        dev.employeeName = "Ravi Kumar";
        dev.basicSalary = 50000;

        System.out.println("Employee ID: " + dev.employeeId);
        System.out.println("Employee Name: " + dev.employeeName);
        System.out.println("Basic Salary: " + dev.basicSalary);
        System.out.println("Final Salary: " + dev.calculateSalary());
    }
}