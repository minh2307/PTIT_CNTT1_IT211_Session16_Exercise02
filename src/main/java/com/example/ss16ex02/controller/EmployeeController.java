package com.example.ss16ex02.controller;

import com.example.ss16ex02.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getEmployees() {
        return Arrays.asList(
                new Employee(1L, "John Doe", "Developer"),
                new Employee(2L, "Jane Smith", "Manager"),
                new Employee(3L, "Peter Jones", "Designer")
        );
    }
}