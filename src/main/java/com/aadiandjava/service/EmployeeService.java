package com.aadiandjava.service;



import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import com.aadiandjava.entity.Employee;

public interface EmployeeService {
	
	Employee saveEmployee(Employee employee);
	Page<Employee> getAllEmployees(int page,int size);
	Employee getEmployeeById(int id);
	Employee updateEmployee(int id,Employee employee,MultipartFile file);

}
