package com.tvs.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tvs.model.Vehicle;

@RestController
public class EmployeeController {
	
	

	@GetMapping("/")
	public String home()
	{
		return "this is home page , welcome all";
	}
	
	@GetMapping("/aboutus")
	public String aboutus()
	{
		return "this is about page";
	}
	
	@GetMapping("/vehicles")
	public List<Vehicle> getAllVehicles()
	{
		List<Vehicle> vehicles = new ArrayList<Vehicle>();
		vehicles.add(new Vehicle(1,"jupiter" , 50, 60000));
		vehicles.add(new Vehicle(2,"ntorque" , 40, 70000));
		vehicles.add(new Vehicle(3,"iqube" , 70, 90000));

		return vehicles;
	}
	
	
	
	
}
