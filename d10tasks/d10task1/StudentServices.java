package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.entity.StudentEntity;

@Service 
public class StudentServices {
    private final StudentDAO dao;
    public StudentServices(StudentDAO dao) {
        this.dao = dao;
    }
    public StudentEntity addStudentdetails(StudentEntity students){
        return dao.addStudentdetails(students);
    }
    public List<StudentEntity> getStudentdetails(StudentEntity students){
        return dao.getStudentdetails(students);
    }
    public StudentEntity getStudentById(int id){
        return dao.getStudentById(id);
    }
    public StudentEntity updateById(int id,StudentEntity students){
        return dao.updateById(id,students);
    }
    public void deleteById(int id){
        dao.deleteById(id);
    }
    public StudentEntity getStudentBydepartment(String department) {
        return dao.getStudentBydepartment(department);
    }
    public List<StudentEntity> getStudentByfee_status(String fee_status) {
        return dao.getStudentByfee_status(fee_status);
    }
}

