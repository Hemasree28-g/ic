package com.example.demoday2.Service;

 import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demoday2.DAO.StudentDAO;
import com.example.demoday2.model.StudentEntity;

@Service 
public class StudentService {
    private final StudentDAO dao;
    public StudentService(StudentDAO dao){
        this.dao=dao;
    }
    public StudentEntity addStudent(StudentEntity student){
        return dao.saveStudent(student);
    }
    public List<StudentEntity>getAllStu(){
        return dao.getAllStudents();
    }
    public StudentEntity getStudById(int id){
        return dao.getStudentById(id);
    }
    public void delestubyid(int id){
        dao.deleteStudent(id);
    }

    public StudentEntity updateStud(int id,StudentEntity student){
        return dao.updateStudent(id, student);
    }
}
