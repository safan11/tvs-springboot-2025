package com.tvs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tvs.entity.Employee;
import com.tvs.repository.EmployeeRepository;

@RestController
public class EmployeeController {

	@Autowired
	EmployeeRepository employeeRepository;
	
	@PostMapping("/addemployee")
	public Employee addEmployee(@RequestBody Employee employee)
	{
	  Employee emp=	employeeRepository.save(employee);
		return emp;
	}
	
	
	@GetMapping("/getallemployee")
	public List<Employee> getAllemployee()
	{
		return employeeRepository.findAll();
	}

	
	@GetMapping("/getemployeebyid/{id}")
	public Employee getEmployeeById(@PathVariable int id)
	{
	
		return employeeRepository.findById(id).get();
	}
	
	@DeleteMapping("/deleteemployeebyid/{id}")
	public String deleteEmployeeById(@PathVariable int id)
	{    
	    
		  if(employeeRepository.existsById(id))
		  {
			  employeeRepository.deleteById(id);
			  return "employee deleted successfully";
		  }
			  
		return "Id Not found , for delete";
	}
	
	
	@PutMapping("/updateemployeebyid/{id}")
	public String updateEmployeeById(@PathVariable int id,@RequestBody Employee employee)
	{
		if(employeeRepository.existsById(id))
		{
			Employee updateEmp=employeeRepository.findById(id).get();
			updateEmp.setSalary(employee.getSalary());

			employeeRepository.save(updateEmp);
			return "employee updated";
		}
		
	   return "no employee id found ";
			  
     }
	
	
	@PatchMapping("/updateempbyid/{id}")
	public String updateEmployeeById2(@PathVariable int id, @RequestBody Employee employee)
	{
		if(employeeRepository.existsById(id))
		{
			Employee updateEmp=employeeRepository.findById(id).get();
			
			if(employee.getName()!=null)
			{
				updateEmp.setName(employee.getName());
			}
			if(employee.getAge()!=0)
			{
				updateEmp.setAge(employee.getAge());
			}
			
			if(employee.getDept()!=null)
			{
				updateEmp.setDept(employee.getDept());
			}
			
			if(employee.getSalary()!=0.0)
			{
				updateEmp.setSalary(employee.getSalary());
			}
			
			 employeeRepository.save(updateEmp);
			
			return "employee partially updated";
		}
		
		return "no id found to update";
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
