package com.example.demoday2.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.example.demoday2.Service.StudentService;
import com.example.demoday2.model.StudentEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController 
public class StudentController { 

    public final StudentService service;

    public StudentController(StudentService service){
        this.service =service;
    }
    @GetMapping
    public String name() {
        return "Hello World";
    }
    @PostMapping
    public  StudentEntity addStudent(@RequestBody StudentEntity student){
        return service.addStudent(student);
    }
    @GetMapping("/getstud")
    public List<StudentEntity>getStud(){
        return service.getAllStu();
    }
    @GetMapping("/getid/{id}")
        public StudentEntity getbyid(@PathVariable int id){
            return service.getStudById(id);
        }
        @DeleteMapping ("/delete/{id}")
        public String deletestud(@PathVariable int id){
            try{
                service.delestubyid(id);
                return "deleted";
            }
            catch(Exception e){
                return "Errorrrrr";
            }
        }
        @PutMapping("/update/{id}")
        public StudentEntity updstud(@PathVariable int id,@RequestBody StudentEntity student){
                return service.updateStud(id, student);
        }
        
    }

    
    
    
