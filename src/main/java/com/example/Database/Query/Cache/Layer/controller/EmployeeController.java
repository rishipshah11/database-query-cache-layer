package com.example.Database.Query.Cache.Layer.controller;

import com.example.Database.Query.Cache.Layer.model.Employee;
import com.example.Database.Query.Cache.Layer.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/{dept}")
    public List<Employee> getEmployees(@PathVariable String dept,
                                       @RequestParam(defaultValue = "LRU") String cacheType) {
        return service.getEmployeesByDept(dept, cacheType);
    }

    @DeleteMapping("/{dept}")
    public String invalidate(@PathVariable String dept) {
        service.invalidate(dept);
        return "Cache invalidated for " + dept;
    }

    @GetMapping("/cache/stats")
    public String cacheStats() {
        return service.getCacheStats();
    }
}

