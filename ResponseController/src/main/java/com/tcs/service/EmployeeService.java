package com.tcs.service;

import java.util.List;

import com.tcs.entity.Employee;
import com.tcs.exception.IdNotFoundException;
import com.tcs.exception.InvalidAgeException;

public interface EmployeeService { //by default interface methods are public and abstractS
	
	public Employee addEmployee(Employee employee)throws InvalidAgeException; //all method body implemented in EmloyeeServiceImpl
	public List<Employee> getAllEmployee();
	public Employee getEmployeeById(int id)throws IdNotFoundException;
	public String deleteEmployeeById(int id)throws IdNotFoundException;
	public Employee updateEmployeeById(int id,Employee employee)throws IdNotFoundException;
	
	

}
