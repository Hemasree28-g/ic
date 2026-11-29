package dao;

import java.sql.*;
import java.util.*;

import model.Student;
import model.StudentMarks;
import util.DBConnection;

public class StudentDAO {

    public ArrayList<Student> getAllStudents() throws Exception {

        ArrayList<Student> students = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {

            Student s = new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("department"),
                rs.getInt("age")
            );

            students.add(s);
        }

        con.close();

        return students;
    }

    public ArrayList<StudentMarks> getAllMarks() throws Exception {

        ArrayList<StudentMarks> marksList = new ArrayList<>();

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM marks");

        while (rs.next()) {

            StudentMarks m = new StudentMarks(
                rs.getInt("mark_id"),
                rs.getInt("student_id"),
                rs.getString("subject"),
                rs.getInt("marks")
            );

            marksList.add(m);
        }

        con.close();

        return marksList;
    }

    public void addStudent(Student s) throws Exception {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO students VALUES (?, ?, ?, ?)"
        );

        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getStudentName());
        ps.setString(3, s.getDepartment());
        ps.setInt(4, s.getAge());

        ps.executeUpdate();

        con.close();
    }

    public void addMarks(StudentMarks m) throws Exception {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO marks VALUES (?, ?, ?, ?)"
        );

        ps.setInt(1, m.getMarkId());
        ps.setInt(2, m.getStudentId());
        ps.setString(3, m.getSubject());
        ps.setInt(4, m.getMarks());

        ps.executeUpdate();

        con.close();
    }

    public int updateMarks(int markId, int newMarks) throws Exception {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE marks SET marks = ? WHERE mark_id = ?"
        );

        ps.setInt(1, newMarks);
        ps.setInt(2, markId);

        int rows = ps.executeUpdate();

        con.close();

        return rows;
    }

    public int deleteStudent(int studentId) throws Exception {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM students WHERE student_id = ?"
        );

        ps.setInt(1, studentId);

        int rows = ps.executeUpdate();

        con.close();

        return rows;
    }
}