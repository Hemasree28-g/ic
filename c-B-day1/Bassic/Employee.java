import  java.util.Scanner;
public class Employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the monthly salary:");
        double salary = sc.nextDouble();
         System.out.println("Enter total working days:");
        int workingDays = sc.nextInt();
        System.out.println("Enter actual attendance days:");
        int attendance = sc.nextInt();
        if(attendance<0|| workingDays<0||attendance>workingDays){
            System.out.println("invalid");
        }
        else{
            double perDay = salary/workingDays;
            double payable = perDay*attendance;
            System.out.println("");
             System.out.println("Monthly Salary: ₹" + salary);
            System.out.println("Total Working Days: " + workingDays);
            System.out.println("Present Days: " + attendance);
            System.out.println("Absent Days: " + (workingDays - attendance));
            System.out.println("Payable Salary:" + payable);
        }

        sc.close();
    }
}
