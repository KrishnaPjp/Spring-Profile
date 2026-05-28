package com.example.Spring.Profiles.service;


import com.example.Spring.Profiles.entity.Employee;
import com.example.Spring.Profiles.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repository;

    // Save Employee
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get Employee By Id
    public Employee getEmployeeById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Delete Employee
    public String deleteEmployee(int id) {
        repository.deleteById(id);
        return "Employee Deleted Successfully";
    }
}