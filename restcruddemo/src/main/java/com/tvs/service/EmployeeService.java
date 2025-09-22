package com.tvs.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tvs.entity.Employee;
import com.tvs.exception.InValidAgeException;
import com.tvs.repository.EmployeeRepository;

@Service
public class EmployeeService implements IEmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;
	
	
	@Override
	public Employee addEmployee(Employee employee) {
		 if(employee.getAge()<22)
		 {
		    throw new InValidAgeException("age is less");
		 }
		
		return employeeRepository.save(employee);
	}

	
	
	@Override
	public List<Employee> viewAllEmployee() {
		return employeeRepository.findAll();
	}

}
