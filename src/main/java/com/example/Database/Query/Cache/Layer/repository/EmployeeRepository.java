package com.example.Database.Query.Cache.Layer.repository;

import com.example.Database.Query.Cache.Layer.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartment(String department);
}
