package com.tvs.service;

import java.util.List;

import com.tvs.entity.Employee;

public interface IEmployeeService {

	    //basic crud
	   Employee addEmployee(Employee employee);
	   List<Employee> viewAllEmployee();
	   Employee findEmployeeById(int id);
	   String deleteEmployeeById(int id);
	   Employee updateEmployeeById(int id,Employee employee);
	   
	   
	   //query methods 
	   List<Employee> findByDept(String dept);
	   List<Employee> findByAgeGreaterThan(int age);
	   List<Employee> findByAgeLessThan(int age);
}
