package com.test.CollegeManager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.CollegeManager.model.Employee;
import com.test.CollegeManager.service.EmployeeService;

@RestController
@RequestMapping("admin")
public class EmployeeController {
	
	@Autowired
	private final EmployeeService employeeService;
	
	
	public EmployeeController(EmployeeService employeeService)
	{
	
		this.employeeService = employeeService;
	}


	@PostMapping("/addEmployee")
	public String addEmployee(@RequestBody Employee employee )
	{
		return employeeService.addEmployee(employee);
	}
	
	@DeleteMapping("/deleteEmployee/{empId}")
	public String deleteEmployee(@PathVariable int empId)
	{
		return employeeService.deleteEmployee(empId);
	}
	
	@GetMapping("/viewEmployee")
	public List<Employee> viewEmployee()
	{
		return employeeService.viewEmployee();
	}

}
