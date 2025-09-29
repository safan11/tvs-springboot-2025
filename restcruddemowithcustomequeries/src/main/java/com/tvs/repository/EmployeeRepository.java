package com.tvs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tvs.entity.Employee;
import java.util.List;



public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	 List<Employee> findByDept(String name);
	 List<Employee> findByAgeGreaterThan(int age);
	 List<Employee> findByAgeLessThan(int age);
	
	
	
}
