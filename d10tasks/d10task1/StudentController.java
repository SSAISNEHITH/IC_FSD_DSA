package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.StudentEntity;
import com.example.demo.services.StudentServices;

@RestController 
@RequestMapping ("/api")
public class StudentController {
    public  final StudentServices services;
    public StudentController(StudentServices services){
        this.services=services;
    }
    @PostMapping("/students")
    public StudentEntity addStudentEntity(@RequestBody StudentEntity students){
        return services.addStudentdetails(students);
    }
    @GetMapping ("/students")
    public List<StudentEntity> getStudentdetails(StudentEntity students){
        return services.getStudentdetails(students);
    }
    @GetMapping ("/students/{id}")
    public StudentEntity getStudentById(@PathVariable int id){
        return services.getStudentById(id);
    }
    @GetMapping ("/students/department/{department}")
    public StudentEntity getStudentBydepartment(@PathVariable String department){
        return services.getStudentBydepartment(department);
    }
    @GetMapping ("/students/fee_status/{fee_status}")
    public List<StudentEntity> getStudentByfee_status(@PathVariable String fee_status){
        return services.getStudentByfee_status(fee_status);
    }
    @PutMapping ("/students/{id}")
    public StudentEntity updateById(@PathVariable int id,@RequestBody StudentEntity students){
        return services.updateById(id,students);
    }
    @DeleteMapping ("/students/{id}")
    public void deleteById(@PathVariable int id){
        services.deleteById(id);
    }
}
