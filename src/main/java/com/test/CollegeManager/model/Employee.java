package com.test.CollegeManager.model;

public class Employee {
	private int empID;
   private String name ,email,phone,designation;
   
   public Employee() {
	   super();
	   //default
   }

public Employee(int empID, String name, String email, String phone, String designation) {
	super();
	this.empID = empID;
	this.name = name;
	this.email = email;
	this.phone = phone;
	this.designation = designation;
}

public int getEmpID() {
	return empID;
}

public void setEmpID(int empID) {
	this.empID = empID;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public String getPhone() {
	return phone;
}

public void setPhone(String phone) {
	this.phone = phone;
}

public String getDesignation() {
	return designation;
}

public void setDesignation(String designation) {
	this.designation = designation;
}
   
   
}
