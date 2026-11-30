import java.sql.*;

public class StudentDAO {

    public void addStudent(int id, String name, int age,
                           String department, double marks) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, department);
            ps.setDouble(5, marks);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Added Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewStudents() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nStudent Records");
            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + " | " +
                        rs.getString("student_name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("department") + " | " +
                        rs.getDouble("marks"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Student Marks
    public void updateStudent(int id, double marks) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "UPDATE students SET marks=? WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Updated Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "DELETE FROM students WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Deleted Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}