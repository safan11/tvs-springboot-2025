package com.tvs.service;

// Importing required classes
import java.time.LocalDateTime;   // To handle createdDate and updatedDate
import java.util.ArrayList;       // To store DTOs in a list
import java.util.List;            // For returning lists of employees
import java.util.Optional;        // For handling possible null values from repository

import org.modelmapper.ModelMapper;   // Library to map Entity <-> DTO
import org.springframework.beans.factory.annotation.Autowired; // For dependency injection
import org.springframework.stereotype.Service; // Marks this class as a service layer bean

import com.tvs.dto.EmployeeDTO;       // Employee Data Transfer Object (DTO)
import com.tvs.entity.Employee;       // Employee Entity (database model)
import com.tvs.repository.EmployeeRepository; // JPA repository for Employee
import com.tvs.service.IEmployeeService;      // Service Interface

// Service annotation makes this class a Spring-managed bean
@Service
public class EmployeeServiceImpl implements IEmployeeService {

    // Injecting repository dependency to interact with the database
    @Autowired
    private EmployeeRepository employeeRepository;

    // Injecting ModelMapper to convert between Entity and DTO
    @Autowired
    private ModelMapper modelMapper;

    // ------------------ Utility Methods ------------------

    // Convert Employee Entity -> EmployeeDTO
    private EmployeeDTO convertToDTO(Employee employee) {
        // ModelMapper automatically copies matching fields
        return modelMapper.map(employee, EmployeeDTO.class);
    }

    // Convert EmployeeDTO -> Employee Entity
    private Employee convertToEntity(EmployeeDTO employeeDTO) {
        return modelMapper.map(employeeDTO, Employee.class);
    }

    // ------------------ Service Methods ------------------

    // Add a new employee (Create operation)
    @Override
    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {
        // Convert incoming DTO to Entity
        Employee emp = convertToEntity(employeeDTO);

        // Set default values for a new employee
        emp.setDeleted(false); // Employee is active by default
        emp.setCreatedDate(LocalDateTime.now()); // current time as created date
        emp.setUpdatedDate(LocalDateTime.now()); // current time as updated date

        // Save entity to database
        Employee saved = employeeRepository.save(emp);

        // Convert saved entity back to DTO and return
        return convertToDTO(saved);
    }

    // View all employees (Read operation)
    @Override
    public List<EmployeeDTO> viewAllEmployee() {
        // Fetch all employees from DB
        List<Employee> employees = employeeRepository.findAll();

        // Create an empty DTO list to return
        List<EmployeeDTO> result = new ArrayList<EmployeeDTO>();

        // Loop through all employees
        for (Employee emp : employees) {
            // Only include employees who are not deleted
            if (!emp.isDeleted()) {
                EmployeeDTO dto = convertToDTO(emp); // convert entity -> DTO
                result.add(dto); // add to result list
            }
        }
        return result;
    }

    // Find a single employee by ID (Read operation)
    @Override
    public EmployeeDTO findEmployeeById(int id) {
        // Try to find employee by ID (Optional handles null safely)
        Optional<Employee> optional = employeeRepository.findById(id);

        // If not found, throw exception
        if (!optional.isPresent()) {
            throw new RuntimeException("Employee Not Found");
        }

        // Get the employee object
        Employee emp = optional.get();

        // If marked deleted, don't show it
        if (emp.isDeleted()) {
            throw new RuntimeException("Employee is deleted");
        }

        // Convert entity to DTO
        EmployeeDTO employeeDTO = convertToDTO(emp);

        // Business logic: Loan eligibility check
        if (emp.getSalary() > 55000)
            employeeDTO.setLoanEligible("eligible for loan");
        else
            employeeDTO.setLoanEligible("not eligible for loan");

        // Return final DTO with extra info
        return employeeDTO;
    }

    // Soft delete employee (Update operation - mark deleted instead of removing)
    @Override
    public String softDeleteEmployee(int id) {
        // Try to find employee
        Optional<Employee> optional = employeeRepository.findById(id);

        // If not found, throw exception
        if (!optional.isPresent()) {
            throw new RuntimeException("Employee Not Found");
        }

        // Mark employee as deleted
        Employee emp = optional.get();
        emp.setDeleted(true);

        // Save back to DB
        employeeRepository.save(emp);

        // Return confirmation message
        return "Employee with ID " + id + " has been soft deleted.";
    }
}
