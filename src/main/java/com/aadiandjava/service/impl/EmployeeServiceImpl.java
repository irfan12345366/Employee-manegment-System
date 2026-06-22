package com.aadiandjava.service.impl;

import java.io.File;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.aadiandjava.entity.Employee;
import com.aadiandjava.repository.EmployeeRepository;
import com.aadiandjava.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	EmployeeRepository employeeRepository;
	
	EmployeeServiceImpl employeeServiceImpl;

	@Override
	public Employee saveEmployee(Employee employee) {
		if(employee.getDep().equals("IT")) {
			employee.setSalary(40000.00);
		}
		else if(employee.getDep().equals("HR")) {
			employee.setSalary(25000.00);
			
		}else {
			employee.setSalary(15000.00);
		}
		return employeeRepository.save(employee);
		
	
	}

	@Override
	public Page<Employee> getAllEmployees(int page, int size) {
		PageRequest of = PageRequest.of(page, size);
		Page<Employee> employees = employeeRepository.findAll(of);
		return employees;
	}

	@Override
	public Employee getEmployeeById(int id) {
		Optional<Employee> byId = employeeRepository.findById(id);
		Employee employee = null;
		if(byId.isPresent()) {
			employee = byId.get();
		}
		return employee;
	}
	private final String uploadProfilePicturesPath = "C:\\Users\\irfan\\OneDrive\\Desktop";

	@Override
	public Employee updateEmployee(int id, Employee employee,MultipartFile file) {
	//	Employee existingEmployee = employeeServiceImpl.getEmployeeById(id);
		Optional<Employee> byId = employeeRepository.findById(id);
		Employee existingEmployee = null;
		if(byId.isPresent()) {
			existingEmployee = byId.get();
		}
		existingEmployee.setAddress(employee.getAddress());
		existingEmployee.setDep(employee.getDep());
		existingEmployee.setDob(employee.getDob());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setGender(employee.getGender());
		existingEmployee.setMobileNo(employee.getMobileNo());
		existingEmployee.setName(employee.getName());
		
		existingEmployee.setSalary(employee.getSalary());
		String newFileName = "";
		try {
			String fileName = file.getOriginalFilename();
			long value = System.currentTimeMillis();
			 newFileName = value + fileName;
			file.transferTo(new File(uploadProfilePicturesPath + newFileName));
		}catch (Exception e) {
			e.printStackTrace();
		}
		existingEmployee.setProfilePicture(newFileName);
		Employee savedEmployee = employeeRepository.save(existingEmployee);
		
		return savedEmployee;
	}

}
