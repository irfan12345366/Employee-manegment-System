package com.aadiandjava.rest;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.aadiandjava.entity.Employee;
import com.aadiandjava.service.EmployeeService;

@RestController
@RequestMapping("/employee")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeRestController {
	
	@Autowired
	EmployeeService employeeService;
	@GetMapping("/all")
	public Page<Employee> gatAllEmployees(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue = "5") int size) {
		Page<Employee> allEmployees = employeeService.getAllEmployees(page, size);
		
		return allEmployees;
	}
	@PutMapping("/update/{id}")
	public Map<String,Employee> update(@PathVariable int id, @RequestParam String name,
			@RequestParam String email,
			@RequestParam String mobileNo,
			@RequestParam String dep,
			@RequestParam String gender,
			@RequestParam String address,
			@RequestParam String dob,
			@RequestParam(required = false) MultipartFile file) {
		Employee e = new Employee();
		e.setAddress(address);
		e.setDep(dep);
		e.setDob(dob);
		e.setEmail(email);
		e.setGender(gender);
		e.setMobileNo(mobileNo);
		e.setName(name);
		
		Employee employee = employeeService.updateEmployee(id, e, file);
		Map<String,Employee> response = new HashMap<>();
		response.put("Employee", employee);
		return response; 
	}
	
	
	
	
	
	
	
	
	
	
	private final String uploadProfilePicturesPath = "C:\\Users\\irfan\\OneDrive\\Desktop";
	
	@PostMapping("/save")
	public ResponseEntity<Map<String ,Object>> saveEmployee(
			@RequestParam String name,
			@RequestParam String email,
			@RequestParam String mobileNo,
			@RequestParam String dep,
			@RequestParam String gender,
			@RequestParam String address,
			@RequestParam String dob,
			@RequestParam MultipartFile file
			
			) throws Exception {
	//	File folder = new File(uploadProfilePicturesPath);
		Map<String,Object> response = new HashMap<>();
		try {
		String fileName = file.getOriginalFilename();
		
//		Path path = Paths.get(uploadProfilePicturesPath);
//		
//		Files.write(path, file.getBytes());
		long value = System.currentTimeMillis();
//		
		file.transferTo(new File(uploadProfilePicturesPath + value +fileName));
		Employee emp = new Employee();
		
		emp.setAddress(address);
		emp.setDep(dep);
		
		emp.setDob(dob);
		emp.setEmail(email);
		emp.setGender(gender);
		emp.setMobileNo(mobileNo);
		emp.setName(name);
		emp.setProfilePicture(fileName);
		
		Employee savedEmployee =  employeeService.saveEmployee(emp);
		
		
		response.put("message","Employee Saved Successfully");
		response.put("status",true);
		response.put("employee",savedEmployee);
		return ResponseEntity.ok(response);
		}catch(DataIntegrityViolationException e) {
			response.put("message","Duplicate Email Employee already Exists.");
			response.put("status",false);
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		}catch(Exception e) {
			response.put("message","Something went wrong");
			response.put("status",false);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
	}
	@GetMapping("/{id}")
	public Map<String,Employee> getById(@PathVariable int id) {
	Employee employeeById = employeeService.getEmployeeById(id);
	Map<String,Employee>map = new HashMap<>();
	map.put("Employee", employeeById);
	return map;
	
}
	@GetMapping("/get/{fileName}")
	public ResponseEntity<?> getImage(@PathVariable String fileName)throws Exception{
		String path = "C:\\Users\\irfan\\OneDrive\\Pictures\\Screenshots\\";
		File file = new File(path,fileName);
		Resource resource = new UrlResource(file.toURI());
		return ResponseEntity.ok(resource);
		
	}
}
