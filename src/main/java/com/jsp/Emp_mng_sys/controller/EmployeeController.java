package com.jsp.Emp_mng_sys.controller;

import java.util.List;

import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Emp_mng_sys.entity.Employee;
import com.jsp.Emp_mng_sys.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public String createEmp (@Valid @RequestBody Employee employee) {
        return employeeService.createEmp(employee);
    }

    @GetMapping("/{id}")
    public Optional<Employee> fetchById(@PathVariable String id) {
        return employeeService.fetchById(id);
    }

    @GetMapping("/emp")
    public List<Employee> fetchAll() {
        return employeeService.fetchAll();
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable String id) {
        return employeeService.deleteById(id);
    }

    @DeleteMapping
    public String deleteAll() {
        return employeeService.deleteAll();
    }
    
    @PutMapping("/{id}") 
    public String updateEmp( @PathVariable String id, @RequestBody Employee employee) 
    { 
    	return employeeService.updateEmp(id, employee); 
    }
    
}