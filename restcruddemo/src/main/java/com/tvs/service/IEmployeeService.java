package com.tvs.service;

import java.util.List;

import com.tvs.entity.Employee;

public interface IEmployeeService {

	   Employee addEmployee(Employee employee);
	   List<Employee> viewAllEmployee();
	   
}
