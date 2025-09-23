package com.tvs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.tvs.entity.Employee;
import com.tvs.exception.InValidAgeException;
import com.tvs.service.IEmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	IEmployeeService employeeService;
	
	@PostMapping("/employee")
	public Employee addEmployee(@RequestBody Employee employee)
	{
		  return employeeService.addEmployee(employee);
	}
	
	@GetMapping("/employee")
	public List<Employee> getAllEmployee()
	{
		return employeeService.viewAllEmployee();
	}
	
	
	@GetMapping("/employee/{id}")
	public Employee getEmployeeById(@PathVariable int id)
	{
		return employeeService.findEmployeeById(id);
	}
	
	
	@DeleteMapping("/employee/{id}")
	public String deleteEmployeeById(@PathVariable int id)
	{
		return employeeService.deleteEmployeeById(id);
	}
	
	
	
	@PutMapping("/employee/{id}")
	public Employee updateEmployeeById(@PathVariable int id,@RequestBody Employee employee)
	{
		return employeeService.updateEmployeeById(id, employee);
	}
	
	
	@ExceptionHandler(InValidAgeException.class)
	public String displayMsgForAge(InValidAgeException exception)
	{
		return "Exception Occured :" + exception.getMessage() ;
	}
	
	
	
	
	
	
	
}
