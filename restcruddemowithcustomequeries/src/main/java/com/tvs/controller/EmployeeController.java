package com.tvs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tvs.entity.Employee;
import com.tvs.exception.InValidAgeException;
import com.tvs.service.IEmployeeService;

@RestController
@RequestMapping("/api/v2/")
public class EmployeeController {

	@Autowired
	IEmployeeService employeeService;
	
	
	@PostMapping("/employee")
	public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee)
	{
		return new ResponseEntity<Employee>(employeeService.addEmployee(employee), HttpStatus.OK);
	}
	
	@GetMapping("/employee")
	public ResponseEntity<List<Employee>> getAllEmployee()
	{
		return new ResponseEntity<List<Employee>>(employeeService.viewAllEmployee(), HttpStatus.OK);
	}
	
	
	
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable int id)
	{
		return new ResponseEntity<Employee>(employeeService.findEmployeeById(id), HttpStatus.OK);
	}
	
	
	@DeleteMapping("/employee/{id}")
	public ResponseEntity<String> deleteEmployeeById(@PathVariable int id)
	{
		return new ResponseEntity<String>(employeeService.deleteEmployeeById(id), HttpStatus.OK);
	}
	
	@PutMapping("/employee/{id}")
	public ResponseEntity<Employee> updateEmployeeById(@PathVariable int id,@RequestBody Employee employee)
	{
		return new ResponseEntity<Employee>(employeeService.updateEmployeeById(id, employee), HttpStatus.OK );
	}
	
	 @GetMapping("/age/greater/{age}")
	    public ResponseEntity<List<Employee>> getAgeGreaterThan(@PathVariable int age) {
	        return ResponseEntity.ok(employeeService.findByAgeGreaterThan(age));
	   }

	  @GetMapping("/age/less/{age}")
	    public ResponseEntity<List<Employee>> getAgeLessThan(@PathVariable int age) {
	        return ResponseEntity.ok(employeeService.findByAgeLessThan(age));
	   }
	
	
	
}
