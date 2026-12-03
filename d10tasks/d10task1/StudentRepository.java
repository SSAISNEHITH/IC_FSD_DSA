package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.StudentEntity;

@Repository 
public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
    // Custom query methods can be defined here if needed
    
}
