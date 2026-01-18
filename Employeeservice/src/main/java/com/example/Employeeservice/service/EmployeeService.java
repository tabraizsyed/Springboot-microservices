package com.example.Employeeservice.service;

import com.example.Employeeservice.Entity.Employee;
import java.util.List;
public interface EmployeeService {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Integer id);
    Employee saveEmployee(Employee employee);
}
