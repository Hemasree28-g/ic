package com.example.demoday2.DAO;

import java.util.List;


import org.springframework.stereotype.Component;

import com.example.demoday2.Repository.StudentRepository;
import com.example.demoday2.model.StudentEntity;
@Component 
public class StudentDAO {
   private final StudentRepository repository;
    public StudentDAO(StudentRepository repository){
        this.repository = repository;
    }

    public StudentEntity saveStudent(StudentEntity student){
        return repository.save(student);
    }
   //select * from students
    public List<StudentEntity>getAllStudents(){
        return repository.findAll();
    }
    //Reading data by id
    public StudentEntity getStudentById(int id){
        return repository.findById(id).get();
    }
//delete by id
    public void deleteStudent(int id){
        repository.deleteById(id);
    }

    //update
    public StudentEntity updateStudent(int id,StudentEntity student){
        
        StudentEntity oldData = repository.findById(id).orElseThrow();
        
        oldData.setName(student.getName());
        oldData.setDepartment(student.getDepartment());
        oldData.setAge(student.getAge());

        return  repository.save(oldData);
    }
}

