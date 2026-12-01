import java.util.Scanner;

class Att {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total classes:");
        int total = sc.nextInt();

        System.out.println("Enter attended classes:");
        int attended = sc.nextInt();

        double attendance = (attended * 100.0) / total;

        if (total <= 0 || attended < 0 || attended > total) {
            System.out.println("Invalid Input");
        }
        else if (attendance >= 75) {
            System.out.println("Eligible for Exam");
        }
        else {
            System.out.println("Not Eligible for Exam");
        }

        sc.close();
    }
}