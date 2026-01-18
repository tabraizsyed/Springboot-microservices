package com.example.Employeeservice.service;

import com.example.Employeeservice.Entity.Employee;
import com.example.Employeeservice.Repository.EmployeeRepo;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeRepo repo;

    public EmployeeServiceImpl(EmployeeRepo repo){
        this.repo = repo;
    }

    @Override
    @Cacheable(value ="employees")
    public List<Employee> getAllEmployees(){
        return repo.findAll();
    }

    @Override
    @Cacheable(value = "employee", key ="#id")
    public Employee getEmployeeById(Integer id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Employee not Found"));
    }

    @Override
    @CacheEvict(value ={"employees" , "employee"}, allEntries = true)
    public Employee saveEmployee(Employee employee){
        return repo.save(employee);
    }
}
