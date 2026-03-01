package com.example.emp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.emp.entity.Employee;


public interface EmployeeService {
	
	String createEmployee(Employee employee);
	
	
	boolean deleteEmployee(Long id);

	List<Employee> readEmployees();
	
	String updateEmployee(Long id, Employee employee);


	Employee readEmployee(Long id);

}
