import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter basic salary:");
        double salary = sc.nextDouble();

        System.out.println("Enter years of experience:");
        int experience = sc.nextInt();

        double bonus;

        if (salary < 0 || experience < 0) {
            System.out.println("Invalid Input");
        }
        else if (experience < 2) {
            bonus = salary * 5 / 100;
            System.out.println("Bonus Amount: " + bonus);
            System.out.println("Total Salary: " + (salary + bonus));
        }
        else if (experience <= 5) {
            bonus = salary * 10 / 100;
            System.out.println("Bonus Amount: " + bonus);
            System.out.println("Total Salary: " + (salary + bonus));
        }
        else {
            bonus = salary * 15 / 100;
            System.out.println("Bonus Amount: " + bonus);
            System.out.println("Total Salary: " + (salary + bonus));
        }

        sc.close();
    }
}