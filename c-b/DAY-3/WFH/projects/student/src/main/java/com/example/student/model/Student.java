package com.example.student.model;


import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private String studentName;

    @Column(unique = true, nullable = false)
    private String email;

    private String department;

    private int semester;

    private String phoneNumber;

    private double percentage;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(Long studentId, String studentName, String email,
                   String department, int semester,
                   String phoneNumber, double percentage) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.department = department;
        this.semester = semester;
        this.phoneNumber = phoneNumber;
        this.percentage = percentage;
    }

    // Getters and Setters

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
}