package com.tvs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tvs.dto.EmployeeDTO;
import com.tvs.service.IEmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private IEmployeeService employeeService;

    // Add Employee
    @PostMapping
    public EmployeeDTO addEmployee(@RequestBody EmployeeDTO employeeDTO) {
        return employeeService.addEmployee(employeeDTO);
    }

    // Get All Employees
    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return employeeService.viewAllEmployee();
    }

    // Get Employee by ID
    @GetMapping("/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable int id) {
        return employeeService.findEmployeeById(id);
    }

    // Soft Delete Employee
    @PutMapping("/delete/{id}")
    public String softDeleteEmployee(@PathVariable int id) {
        return employeeService.softDeleteEmployee(id);
    }
}