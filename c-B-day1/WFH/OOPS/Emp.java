// Parent class
class Employee {

    int employeeId;
    String name;
    String department;
    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }
    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Department: " + department);
    }

    double calculateSalary() {
        return 0;
    }
}

class TeachingStaff extends Employee {

    String subject;
    int teachingHours;

    TeachingStaff(int employeeId, String name, String department,
                  String subject, int teachingHours) {

        super(employeeId, name, department);

        this.subject = subject;
        this.teachingHours = teachingHours;
    }

    @Override
    double calculateSalary() {
        return teachingHours * 500;
    }
    @Override
    void displayDetails() {

        System.out.println("\n--- Teaching Staff Details ---");

        super.displayDetails();

        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}
class NonTeachingStaff extends Employee {

    String jobRole;
    int workingHours;
    NonTeachingStaff(int employeeId, String name, String department,
                     String jobRole, int workingHours) {

        super(employeeId, name, department);

        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }
    @Override
    double calculateSalary() {
        return workingHours * 300;
    }
    @Override
    void displayDetails() {

        System.out.println("\n--- Non-Teaching Staff Details ---");

        super.displayDetails();

        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}
public class Emp {

    public static void main(String[] args) {
        TeachingStaff t1 = new TeachingStaff(
                101, "Hema", "Computer Science",
                "Java", 40
        );
        NonTeachingStaff n1 = new NonTeachingStaff(
                102, "Ravi", "Administration",
                "Office Assistant", 40
        );
        t1.displayDetails();

        n1.displayDetails();
    }
}