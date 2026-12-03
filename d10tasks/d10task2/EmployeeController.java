package com.example.D10task2.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.D10task2.model.EmployeeEntity;
import com.example.D10task2.services.EmployeeServices;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeServices employeeServices;

    @PostMapping
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee) {
        return employeeServices.addEmployee(employee);
    }

    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return employeeServices.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Optional<EmployeeEntity> getEmployeeById(@PathVariable int id) {
        return employeeServices.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public EmployeeEntity updateEmployee(@PathVariable int id,
                                         @RequestBody EmployeeEntity employee) {
        employee.setId(id);
        return employeeServices.updateEmployee(employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeServices.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    @GetMapping("/department/{department}")
    public List<EmployeeEntity> getEmployeesByDepartment(
            @PathVariable String department) {
        return employeeServices.getEmployeesByDepartment(department);
    }

    @GetMapping("/designation/{designation}")
    public List<EmployeeEntity> getEmployeesByDesignation(
            @PathVariable String designation) {
        return employeeServices.getEmployeesByDesignation(designation);
    }

    @GetMapping("/salary/above/{amount}")
    public List<EmployeeEntity> getEmployeesBySalary(
            @PathVariable double amount) {
        return employeeServices.getEmployeesBySalary(amount);
    }
}

