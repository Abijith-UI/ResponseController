package com.tcs.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.entity.Employee;
import com.tcs.exception.IdNotFoundException;
import com.tcs.exception.InvalidAgeException;
import com.tcs.repository.EmployeeRepository;
import com.tcs.util.AppConstant;


@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	EmployeeRepository employeerepository;
	
	
	@Override
	public Employee addEmployee(Employee employee) throws InvalidAgeException {
		
		if(employee.getAge()<22) {
			throw new InvalidAgeException(AppConstant.AGE_INVALID_MESSAGE);
		}
		
		return employeerepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployee() {
		
		return employeerepository.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) throws IdNotFoundException {
		return employeerepository.findById(id).orElseThrow(()->new IdNotFoundException(AppConstant.ID_INVALID_MESSGAE));
		
	}

	@Override
	public String deleteEmployeeById(int id) throws IdNotFoundException {
		if(!employeerepository.existsById(id)) 
			throw new IdNotFoundException("No id is found to delete");
			employeerepository.deleteById(id);
		return "the selected id" + " "+id+"is deleted";
	}

	@Override
	public Employee updateEmployeeById(int id,Employee employee)throws IdNotFoundException {

		Employee employee2 = employeerepository.findById(id).orElseThrow(()->new IdNotFoundException("id not found"));
		employee2.setName(employee.getName());
		employee2.setDept(employee.getDept());
		employee2.setAge(employee.getAge());
		employee2.setSalary(employee.getSalary());
		
		return employee2;
	}

}
