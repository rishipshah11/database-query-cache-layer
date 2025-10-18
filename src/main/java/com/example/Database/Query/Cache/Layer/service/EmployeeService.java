package com.example.Database.Query.Cache.Layer.service;


import com.example.Database.Query.Cache.Layer.cache.CacheManager;
import com.example.Database.Query.Cache.Layer.exception.CacheException;
import com.example.Database.Query.Cache.Layer.model.Employee;
import com.example.Database.Query.Cache.Layer.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository repository;
    private final CacheManager<String, List<Employee>> cacheManager;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
        this.cacheManager = new CacheManager<>(5); // Capacity = 5
    }

    public List<Employee> getEmployeesByDept(String dept, String cacheType) {
        String key = "dept:" + dept;
        List<Employee> cached = cacheManager.get(key, cacheType);

        if (cached != null) {
            logger.info("✅ Served from Cache [{}]", cacheType);
            return cached;
        }

        logger.info("Fetching from DB for department: {}", dept);
        List<Employee> employees = repository.findByDepartment(dept);
        if (employees == null)
            throw new CacheException("Department not found: " + dept);

        cacheManager.put(key, employees, cacheType);
        return employees;
    }

    public void invalidate(String dept) {
        String key = "dept:" + dept;
        cacheManager.invalidate(key);
    }

    public String getCacheStats() {
        return cacheManager.getMetrics().toString();
    }
}
