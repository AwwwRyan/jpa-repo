package com.example.demo_jpa.controller;

import com.example.demo_jpa.entity.Employee;
import com.example.demo_jpa.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeRepo repo;

    @GetMapping("/getEmployee")
    public List<Employee> getAllEmployee() {
        return repo.findAll();
    }

    @PostMapping("/createEmployee")
    public Employee createEmployee(@RequestBody Employee employee) {
        return repo.save(employee);
    }
}