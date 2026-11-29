class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // 1. Retrieve Students From Database

        System.out.println("========== RETRIEVE STUDENTS ==========");

        dao.retrieveStudents();

        // 2. Display All Students

        dao.displayStudents();

        // 3. Search Student By ID

        System.out.println("\n========== SEARCH STUDENT ==========");

        dao.searchStudent(102);

        // 4. Display Students By Department

        System.out.println("\n========== DEPARTMENT-WISE STUDENTS ==========");

        dao.displayByDepartment("CSE");

        // 5. Update Student Marks

        System.out.println("\n========== UPDATE MARKS ==========");

        dao.updateMarks(101, 95.5);

        // Display After Update

        dao.searchStudent(101);

        // 6. Delete Student

        System.out.println("\n========== DELETE STUDENT ==========");

        dao.deleteStudent(105);
        dao.displayStudents();
        System.out.println("\n========== TOTAL STUDENTS ==========");

        dao.displayTotalStudents();
    }
}