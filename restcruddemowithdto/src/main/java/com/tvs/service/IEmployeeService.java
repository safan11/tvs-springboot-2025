package com.tvs.service;

import java.util.List;

import com.tvs.dto.EmployeeDTO;
import com.tvs.entity.Employee;

public interface IEmployeeService {


    EmployeeDTO addEmployee(EmployeeDTO employeeDTO);
    List<EmployeeDTO> viewAllEmployee();
    EmployeeDTO findEmployeeById(int id);
    String softDeleteEmployee(int id);
	   
}
