package com.example.demopro.Controller;
import com.example.demopro.model.Student;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private ArrayList<Student> students = new ArrayList<>();
    public StudentController() {
        students.add(new Student(101, "Rahul", 21, "Male",
                "CSE", "rahul@gmail.com", 85.5));
        students.add(new Student(102, "Priya", 20, "Female",
                "ECE", "priya@gmail.com", 92.0));
        students.add(new Student(103, "Arun", 22, "Male",
                "CSE", "arun@gmail.com", 78.5));
        students.add(new Student(104, "Sneha", 21, "Female",
                "IT", "sneha@gmail.com", 88.0));
    }
    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return "Student not found";
    }
    @GetMapping("/department")
    public List<Student> getByDepartment(@RequestParam String name) {

        return students.stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }
    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {

        return students.stream()
                .filter(s -> s.getStudentName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }
    @GetMapping("/filter")
    public List<Student> filterByMarks(@RequestParam double minMarks) {

        return students.stream()
                .filter(s -> s.getMarks() >= minMarks)
                .collect(Collectors.toList());
    }
    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);

        return "Student added successfully";
    }
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                students.remove(s);

                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }
    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }
    @GetMapping("/topper")
    public List<Student> getTopStudents() {

        return students.stream()
                .filter(s -> s.getMarks() > 90)
                .collect(Collectors.toList());
    }
    @GetMapping("/search/filter")
    public List<Student> searchByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        return students.stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department)
                        && s.getGender().equalsIgnoreCase(gender))
                .collect(Collectors.toList());
    }
    @GetMapping("/highest")
    public Object getHighestMarksStudent() {

        return students.stream()
                .max((s1, s2) -> Double.compare(s1.getMarks(), s2.getMarks()))
                .orElse(null);
    }
    @GetMapping("/average")
    public double getAverageMarks() {

        if (students.isEmpty()) {
            return 0;
        }
        return students.stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0);
    }
}