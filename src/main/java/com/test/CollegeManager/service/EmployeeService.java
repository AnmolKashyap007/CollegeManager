package com.test.CollegeManager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.test.CollegeManager.model.Employee;
import com.test.CollegeManager.repository.EmployeeRepository;

@Service
public class EmployeeService {
	private EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository)
	{
		
		this.employeeRepository = employeeRepository;
	}

	public String addEmployee(Employee employee) 
	{
		// TODO Auto-generated method stub
		return employeeRepository.addEmployee(employee);
	}

	public String deleteEmployee(int empId)
	{
		// TODO Auto-generated method stub
		return employeeRepository.deleteEmployee(empId);
	}

	public List<Employee> viewEmployee() 
	{
		// TODO Auto-generated method stub
		return employeeRepository.viewEmployee();
	}
	
	

}
