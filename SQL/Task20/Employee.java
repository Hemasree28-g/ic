
public class Employee{
    private int employeeId;
    private String employeeName;
    private String email;
    private String phone;
    private String department;
    private double salary;
    public Employee(int employeeId,String employeeName,String email,String phone,String department,double salary){
         this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.salary = salary;
    }
        public int getEmployeeId() {
        return employeeId;
        }
        public String getEmail(){
            return email;
        }
        public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}