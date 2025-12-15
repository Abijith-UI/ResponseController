package com.tcs.controller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.entity.Employee;
import com.tcs.exception.IdNotFoundException;
import com.tcs.exception.InvalidAgeException;
import com.tcs.service.EmployeeService;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

	@Autowired
	EmployeeService employeeservice;
	
	
	@PostMapping("/employee")
	public Employee addemployee(@RequestBody Employee employee) throws InvalidAgeException {
		return employeeservice.addEmployee(employee);
	}
	
	
	@GetMapping("/employee")
	public List<Employee> getAllEmployees(){
		return employeeservice.getAllEmployee();
	}
	
	@GetMapping("/employee/{id}")
	public Employee getEmployeeById(@PathVariable int id) throws IdNotFoundException {
		return employeeservice.getEmployeeById(id);
	}
	
	
	@DeleteMapping("/employee/{id}")
	public String deleteEmployeeById(@PathVariable int id) throws IdNotFoundException {
		return employeeservice.deleteEmployeeById(id);
	}
	
	@PutMapping("/employee/{id}")
	public Employee updateEmployeeById(@PathVariable int id,@RequestBody Employee employee) throws IdNotFoundException {
		return employeeservice.updateEmployeeById(id, employee);
	}
	
	
	
	
}
