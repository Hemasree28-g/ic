import java.sql.*;
import java.util.ArrayList;

class StudentDAO {

    ArrayList<Student> studentList = new ArrayList<>();

    // 1. Retrieve All Students From MySQL

    public void retrieveStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            studentList.clear();

            while (rs.next()) {

                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                studentList.add(s);
            }

            System.out.println("Students retrieved successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 2. Display All Students Using Enhanced For Loop

    public void displayStudents() {

        System.out.println("\n========== ALL STUDENTS ==========");

        for (Student s : studentList) {

            s.displayStudent();
        }
    }

    // 3. Search Student By ID From ArrayList

    public void searchStudent(int studentId) {

        boolean found = false;

        for (Student s : studentList) {

            if (s.getStudentId() == studentId) {

                System.out.println("\nStudent Found");

                s.displayStudent();

                found = true;

                break;
            }
        }

        if (!found) {

            System.out.println("Student Not Found");
        }
    }

    // 4. Display Students By Department

    public void displayByDepartment(String department) {

        boolean found = false;

        System.out.println("\nStudents in " + department + " Department");

        for (Student s : studentList) {

            if (s.getDepartment().equalsIgnoreCase(department)) {

                s.displayStudent();

                found = true;
            }
        }

        if (!found) {

            System.out.println("No students found in this department");
        }
    }

    // 5. Update Student Marks In MySQL And ArrayList

    public void updateMarks(int studentId, double marks) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE students SET marks = ? WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, marks);
            ps.setInt(2, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (Student s : studentList) {

                    if (s.getStudentId() == studentId) {

                        s.setMarks(marks);

                        break;
                    }
                }

                System.out.println("Student marks updated successfully");

            } else {

                System.out.println("Student Not Found in Database");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 6. Delete Student From MySQL And ArrayList

    public void deleteStudent(int studentId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (Student s : studentList) {

                    if (s.getStudentId() == studentId) {

                        studentList.remove(s);

                        break;
                    }
                }

                System.out.println("Student deleted successfully");

            } else {

                System.out.println("Student Not Found in Database");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 7. Display Total Number Of Students

    public void displayTotalStudents() {

        System.out.println("\nTotal Students: " + studentList.size());
    }
}