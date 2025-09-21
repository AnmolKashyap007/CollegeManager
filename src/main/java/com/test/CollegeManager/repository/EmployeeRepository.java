package com.test.CollegeManager.repository;

import java.sql.JDBCType;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.CollegeManager.Mapper.EmployeeMapper;
import com.test.CollegeManager.model.Employee;

@Repository
public class EmployeeRepository {
	
	private final JdbcTemplate template;
	
	public EmployeeRepository(JdbcTemplate template)
	{
		this.template = template;
	}

	public String addEmployee(Employee employee) {
		// TODO Auto-generated method stub
		String message="";
		String insertQuery = "insert into employee(empID, name, email, phone, designation) values (?,?,?,?,?)";
		 int status = template.update(insertQuery, employee.getEmpID() ,employee.getName(),
				                       employee.getEmail(), employee.getPhone(), employee.getDesignation());
		if(status >0)
		{
			message =" data save  successfully";
		}
		return message;
	}

	public String deleteEmployee(int empId) {
		// TODO Auto-generated method stub
		String message="" ;
		
		String deleteQuery = "DELETE FROM employee WHERE empId =? ";
	             int status =	   template.update(deleteQuery, empId);
	           if(status >0) 
	           {
	        	   message = "Employee deleted Successfully";
	           }
	           else
	           {
	        	   message = "not deleted /failed";
	           }
	       return message;    
	    }

	public List<Employee> viewEmployee() {
		// TODO Auto-generated method stub
          String sql = "SELECT * FROM employee";
          
      List<Employee> empList =     template.query(sql, new EmployeeMapper());
          
          return empList;
	}

}
