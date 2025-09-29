package com.tvs.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tvs.entity.Employee;
import com.tvs.exception.IdNotFoundException;
import com.tvs.exception.InValidAgeException;
import com.tvs.repository.EmployeeRepository;
import com.tvs.util.AppConstant;

@Service
public class EmployeeService implements IEmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;
	
	
	@Override
	public Employee addEmployee(Employee employee) {
		 if(employee.getAge()<22)
		 {
		    throw new InValidAgeException(AppConstant.INVALID_AGE_MESSAGE);
		 }
		
		return employeeRepository.save(employee);
	}

	
	
	@Override
	public List<Employee> viewAllEmployee() {
		return employeeRepository.findAll();
	}



	@Override
	public Employee findEmployeeById(int id) {
		  
		 return  employeeRepository.findById(id).orElseThrow(()->new IdNotFoundException(AppConstant.ID_NOT_FOUND_MSG));
	}



	@Override
	public String deleteEmployeeById(int id) {
		     
		Employee emp=  employeeRepository.findById(id).orElseThrow(()->new IdNotFoundException(AppConstant.ID_NOT_FOUND_MSG));
		 employeeRepository.delete(emp);   
		
		return AppConstant.EMPLOYEE_DELETE_MSG + id;
	}



	@Override
	public Employee updateEmployeeById(int id, Employee employee) {
		Employee emp=  employeeRepository.findById(id).orElseThrow(()->new IdNotFoundException("no id present to delete"));
        
		if(employee.getSalary()<=emp.getSalary())
			throw new RuntimeException("Salary cannot be decreased");
		
		
		emp.setName(employee.getName());
        emp.setDept(employee.getDept());
        
        emp.setSalary(employee.getSalary());
        emp.setAge(employee.getAge());
        
        
		
		return employeeRepository.save(emp);
	}



	@Override
	public List<Employee> findByDept(String dept) {
		return employeeRepository.findByDept(dept);
	}



	@Override
	public List<Employee> findByAgeGreaterThan(int age) {
		return employeeRepository.findByAgeGreaterThan(age);
	}



	@Override
	public List<Employee> findByAgeLessThan(int age) {
		return employeeRepository.findByAgeLessThan(age);
	}

}
