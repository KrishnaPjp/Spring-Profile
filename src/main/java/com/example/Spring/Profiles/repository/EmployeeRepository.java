package com.example.Spring.Profiles.repository;

import com.example.Spring.Profiles.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}