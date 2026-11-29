class StudentResult {

    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    // Constructor
    StudentResult(int resultId, int studentId, String studentName,
                  String subject, int marks, String result) {

        this.resultId = resultId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.result = result;
    }

    // Getters
    public int getResultId() {
        return resultId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubject() {
        return subject;
    }

    public int getMarks() {
        return marks;
    }

    public String getResult() {
        return result;
    }

    // Setters
    public void setMarks(int marks) {
        this.marks = marks;
    }

    public void setResult(String result) {
        this.result = result;
    }

    // Display Details
    public void displayDetails() {

        System.out.println("Result ID: " + resultId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Subject: " + subject);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + result);
    }
}