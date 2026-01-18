package com.example.department_service.controller;

import com.example.department_service.Repository.DepartmentRepo;
import com.example.department_service.entity.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    DepartmentRepo repo;

    @PostMapping
    public Department save(@RequestBody Department d){
        return repo.save(d);
    }

    @GetMapping("/{id}")
    public Department get(@PathVariable Integer id){
        return repo.findById(id).orElseThrow(() ->new RuntimeException("Department not found"));
    }

    public List<Department> getAll(){
        return repo.findAll();
    }

}
