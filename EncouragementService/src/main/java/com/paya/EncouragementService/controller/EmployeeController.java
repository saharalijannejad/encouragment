package com.paya.EncouragementService.controller;

import com.paya.EncouragementService.entity.Employee;
import com.paya.EncouragementService.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    @GetMapping
    public Page<Employee> getEmployees(@RequestParam int page, @RequestParam int size) {
        return service.getEmployees(page, size);
    }
}