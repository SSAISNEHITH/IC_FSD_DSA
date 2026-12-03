package com.example.demo.entity;

import java.sql.Date;

import org.hibernate.validator.constraints.UniqueElements;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "student")
public class StudentEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @NotNull
    @Column (length=100)
    String student_name;
    @NotNull
    @Column(unique = true)
    String email;
    @NotNull
    Long phone_number;
    @NotNull 
    String department;
    @NotNull 
    int year;
    @NotNull
    Date dob;
    String fee_status;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getStudent_name() {
        return student_name;
    }
    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public Long getPhone_number() {
        return phone_number;
    }
    public void setPhone_number(Long phone_number) {
        this.phone_number = phone_number;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public Date getDob() {
        return dob;
    }
    public void setDob(Date dob) {
        this.dob = dob;
    }
    public String getFee_status() {
        return fee_status;
    }
    public void setFee_status(String fee_status) {
        this.fee_status = fee_status;
    }
}
