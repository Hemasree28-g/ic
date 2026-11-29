import java.sql.*;

class ResultDAO implements ResultOperations {

    // 1. Insert Examination Result
    @Override
    public void insertResult(StudentResult s) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO exam_results VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.getResultId());
            ps.setInt(2, s.getStudentId());
            ps.setString(3, s.getStudentName());
            ps.setString(4, s.getSubject());
            ps.setInt(5, s.getMarks());
            ps.setString(6, s.getResult());

            ps.executeUpdate();

            System.out.println("Result Inserted Successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 2. Retrieve Results Using Student ID
    @Override
    public void retrieveResults(int studentId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM exam_results WHERE studentId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Result ID: " + rs.getInt("resultId"));
                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Student Name: " + rs.getString("studentName"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("Result: " + rs.getString("result"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("Student Results Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 3. Update Examination Marks
    @Override
    public void updateMarks(int resultId, int marks) {

        try {

            Connection con = DBConnection.getConnection();

            String result = marks >= 35 ? "Pass" : "Fail";

            String query =
                "UPDATE exam_results SET marks = ?, result = ? WHERE resultId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, marks);
            ps.setString(2, result);
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Marks Updated Successfully");

            } else {

                System.out.println("Result ID Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 4. Display Students Who Scored Above 80
    @Override
    public void displayAbove80() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM exam_results WHERE marks > 80";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Student Name: " + rs.getString("studentName"));
                System.out.println("Subject: " + rs.getString("subject"));
                System.out.println("Marks: " + rs.getInt("marks"));

                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 5. Calculate Average Marks
    @Override
    public void calculateAverageMarks() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT AVG(marks) AS averageMarks FROM exam_results";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Average Marks: " + rs.getDouble("averageMarks"));
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 6. Display Highest Marks
    @Override
    public void displayHighestMarks() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT MAX(marks) AS highestMarks FROM exam_results";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Highest Marks: " + rs.getInt("highestMarks"));
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}