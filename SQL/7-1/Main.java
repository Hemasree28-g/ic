public class Main {

    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Student s1 = new Student(101, "Ravi", 21, "CSE", "ravi@gmail.com");
        Student s2 = new Student(102, "Priya", 22, "ECE", "priya@gmail.com");
        Student s3 = new Student(103, "Kiran", 20, "IT", "kiran@gmail.com");
        // Insert Student Details
        dao.insertStudent(s1);
        dao.insertStudent(s2);
        dao.insertStudent(s3);
        dao.displayStudents();
    }
}