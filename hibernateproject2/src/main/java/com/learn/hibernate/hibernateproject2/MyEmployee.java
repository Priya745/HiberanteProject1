package com.learn.hibernate.hibernateproject2;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "employee")                       // database table name is 'employee'
public class MyEmployee {
	
	@Id                                                        // Primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY)        // to autogenerate values
	@Column(name = "id")                                 // column name is id
	private int employeeId;
	
	@Column(name = "name")
	private String employeeName;
	
	@Column(name = "salary")
	private int employeeSalary;                   //PRIVATE -> achieving encapsulation
	
	@Column(name = "team")
	private String employeeTeam;

	public MyEmployee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public MyEmployee(int employeeID, String employeeName, int employeeSalary, String employeeTeam) {
		super();
		this.employeeId = employeeID;
		this.employeeName = employeeName;
		this.employeeSalary = employeeSalary;
		this.employeeTeam = employeeTeam;	
	}
	
	public MyEmployee( String employeeName, int employeeSalary, String employeeTeam) {
		super();
		this.employeeName = employeeName;
		this.employeeSalary = employeeSalary;
		this.employeeTeam = employeeTeam;	
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public int getEmployeeSalary() {
		return employeeSalary;
	}

	public void setEmployeeSalary(int employeeSalary) {
		this.employeeSalary = employeeSalary;
	}

	public String getEmployeeTeam() {
		return employeeTeam;
	}

	public void setEmployeeTeam(String employeeTeam) {
		this.employeeTeam = employeeTeam;
	}

	@Override
	public String toString() {
		return "MyEmployee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", employeeSalary="
				+ employeeSalary + ", employeeTeam=" + employeeTeam + "]";
	}
	
	
}
