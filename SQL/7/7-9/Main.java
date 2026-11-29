class Main {

    public static void main(String[] args) {

        // Interface reference and implementation object
        ResultOperations dao = new ResultDAO();

        // Create StudentResult Objects
        StudentResult s1 = new StudentResult(
            1, 101, "Ravi", "Java", 90, "Pass"
        );

        StudentResult s2 = new StudentResult(
            2, 102, "Priya", "Python", 85, "Pass"
        );

        StudentResult s3 = new StudentResult(
            3, 103, "Kiran", "SQL", 75, "Pass"
        );

        StudentResult s4 = new StudentResult(
            4, 104, "Arun", "Java", 60, "Pass"
        );

        StudentResult s5 = new StudentResult(
            5, 105, "Sneha", "Python", 95, "Pass"
        );

        // Insert Results
        System.out.println("===== INSERT RESULTS =====");

        dao.insertResult(s1);
        dao.insertResult(s2);
        dao.insertResult(s3);
        dao.insertResult(s4);
        dao.insertResult(s5);

        // Retrieve Results Using Student ID
        System.out.println("\n===== SEARCH STUDENT RESULTS =====");

        dao.retrieveResults(101);

        // Update Marks
        System.out.println("\n===== UPDATE MARKS =====");

        dao.updateMarks(3, 88);

        // Display Students Above 80
        System.out.println("\n===== STUDENTS ABOVE 80 MARKS =====");

        dao.displayAbove80();

        // Calculate Average Marks
        System.out.println("\n===== AVERAGE MARKS =====");

        dao.calculateAverageMarks();

        // Display Highest Marks
        System.out.println("\n===== HIGHEST MARKS =====");

        dao.displayHighestMarks();
    }
}