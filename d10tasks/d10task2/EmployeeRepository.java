package com.example.D10task2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.D10task2.model.EmployeeEntity;

/**
 * EmployeeRepository
 */
@Repository 
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {

    List<EmployeeEntity> findByDepartment(String department);

    List<EmployeeEntity> findByDesignation(String designation);

    List<EmployeeEntity> findBySalaryGreaterThan(double amount);

    boolean existsByEmail(String email);

   // Custom query methods can be defined here if needed, for example:
}
