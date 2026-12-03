package com.example.D10task2.services;


import org.springframework.stereotype.Service;
import com.example.D10task2.DAO.EmployeeDAO;
import com.example.D10task2.model.EmployeeEntity;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServices {

    private final EmployeeDAO employeeDAO;

    public EmployeeServices(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        return employeeDAO.addEmployee(employee);
    }

    public List<EmployeeEntity> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    public Optional<EmployeeEntity> getEmployeeById(int id) {
        return employeeDAO.getEmployeeById(id);
    }

    public EmployeeEntity updateEmployee(EmployeeEntity employee) {
        return employeeDAO.updateEmployee(employee);
    }

    public void deleteEmployee(int id) {
        employeeDAO.deleteEmployee(id);
    }

    public List<EmployeeEntity> getEmployeesByDepartment(String department) {
        return employeeDAO.getEmployeesByDepartment(department);
    }

    public List<EmployeeEntity> getEmployeesByDesignation(String designation) {
        return employeeDAO.getEmployeesByDesignation(designation);
    }

    public List<EmployeeEntity> getEmployeesBySalary(double amount) {
        return employeeDAO.getEmployeesBySalary(amount);
    }
}
