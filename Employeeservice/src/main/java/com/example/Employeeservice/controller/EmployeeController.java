package com.example.Employeeservice.controller;

import com.example.Employeeservice.Entity.Employee;
import com.example.Employeeservice.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    EmployeeRepo repo;

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping
    public Employee save(@RequestBody Employee e)
    {
        String url = "http://DEPARTMENT-SERVICE/departments/"+e.getDepartmentNo();
        restTemplate.getForObject(url,Object.class);
        return repo.save(e);
    }

    @GetMapping("/{id}")
    public Employee get(@PathVariable Integer id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found"));
    }

    @GetMapping
    public List<Employee> getAll(){
        return repo.findAll();
    }


}
