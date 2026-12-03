package com.example.D10task2.DAO;
import org.springframework.stereotype.Component;

import com.example.D10task2.model.EmployeeEntity;
import com.example.D10task2.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Component
public class EmployeeDAO {

    private final EmployeeRepository employeeRepository;

    public EmployeeDAO(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        return employeeRepository.save(employee);
    }

    public List<EmployeeEntity> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<EmployeeEntity> getEmployeeById(int id) {
        return employeeRepository.findById(id);
    }

    public EmployeeEntity updateEmployee(EmployeeEntity employee) {
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }

    public List<EmployeeEntity> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }

    public List<EmployeeEntity> getEmployeesByDesignation(String designation) {
        return employeeRepository.findByDesignation(designation);
    }

    public List<EmployeeEntity> getEmployeesBySalary(double amount) {
        return employeeRepository.findBySalaryGreaterThan(amount);
    }

    public boolean emailExists(String email) {
        return employeeRepository.existsByEmail(email);
    }
}
