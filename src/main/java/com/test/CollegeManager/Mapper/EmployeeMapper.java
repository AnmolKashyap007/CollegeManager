package com.test.CollegeManager.Mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.test.CollegeManager.model.Employee;

public class EmployeeMapper implements RowMapper<Employee>
{
  Employee emp = null;
	@Override
	public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
		// TODO Auto-generated method stub
		
		emp =new Employee(rs.getInt("empId") ,rs.getString("name") ,rs.getString("email"),
				       rs.getString("phone"), rs.getString("designation"));
		
		return emp;
	}
  
}
