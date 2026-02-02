package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;

public class EmployeeController {
	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@GetMapping("/employee")
	public String getemployee() {
		return employeeService.getemployeeDetails();
	}
}
