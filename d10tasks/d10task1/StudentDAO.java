package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Repository.StudentRepository;
import com.example.demo.entity.StudentEntity;

@Component 
public class StudentDAO {
    private final StudentRepository repository;
    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }
    public StudentEntity addStudentdetails(StudentEntity students){
        return repository.save(students);
    }
    public List<StudentEntity> getStudentdetails(StudentEntity students){
        return repository.findAll();
    }
    public StudentEntity getStudentById(int id){
        return repository.findById(id).get();
    }
    public StudentEntity updateById(int id,StudentEntity students){
        StudentEntity oldData = repository.findById(id).orElseThrow();
        oldData.setStudent_name(students.getStudent_name());
        oldData.setEmail(students.getEmail());
        oldData.setPhone_number(students.getPhone_number());    
        oldData.setDepartment(students.getDepartment());
        oldData.setYear(students.getYear());
        oldData.setDob(students.getDob());
        oldData.setFee_status(students.getFee_status());
        return repository.save(oldData);
    }
    public void deleteById(int id){
        repository.deleteById(id);
    }
    public StudentEntity getStudentBydepartment(String department) {
        return repository.findAll().stream()
                .filter(student -> department.equals(student.getDepartment()))
                .findFirst()
                .orElseThrow();
    }
    public List<StudentEntity> getStudentByfee_status(String fee_status) {
        return repository.findAll().stream()
                .filter(student -> fee_status.equals(student.getFee_status()))
                .toList();
    }

}
