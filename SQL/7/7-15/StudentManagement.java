import java.sql.*;
import java.util.*;

public class StudentManagement {
    public static void main(String[] args) {

        LinkedHashSet<String> students = new LinkedHashSet<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "root"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT student_name FROM students");

            while (rs.next()) {
                students.add(rs.getString("student_name"));
            }

            System.out.println("Student Names:");
            for (String name : students) {
                System.out.println(name);
            }

            Scanner sc = new Scanner(System.in);

            System.out.println("\nEnter student name to search:");
            String search = sc.nextLine();

            if (students.contains(search)) {
                System.out.println("Student found");
            } else {
                System.out.println("Student not found");
            }

            System.out.println("\nEnter new student name:");
            String newName = sc.nextLine();

            if (students.add(newName)) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO students(student_name) VALUES(?)"
                );

                ps.setString(1, newName);
                ps.executeUpdate();

                System.out.println("Student added successfully");
            } else {
                System.out.println("Student already exists");
            }

            System.out.println("\nEnter student name to remove:");
            String removeName = sc.nextLine();

            if (students.remove(removeName)) {
                System.out.println("Student removed successfully");

                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM students WHERE student_name = ?"
                );

                ps.setString(1, removeName);
                ps.executeUpdate();

            } else {
                System.out.println("Student not found");
            }

            System.out.println("\nUpdated Student Names:");

            for (String name : students) {
                System.out.println(name);
            }

            System.out.println("\nTotal Unique Students: " + students.size());

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}