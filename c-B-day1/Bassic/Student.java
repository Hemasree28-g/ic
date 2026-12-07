import java.util.Scanner;

public class Student {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter student marks:");
        int marks = sc.nextInt();

        System.out.println("Enter attendance percentage:");
        double attendance = sc.nextDouble();

        System.out.println("Enter family income:");
        double income = sc.nextDouble();

        if (marks >= 80 && attendance >= 75 && income <= 250000) {
            System.out.println("Student is Eligible for Scholarship");
        } else {
            System.out.println("Student is Not Eligible for Scholarship");
        }

        sc.close();
    }
}