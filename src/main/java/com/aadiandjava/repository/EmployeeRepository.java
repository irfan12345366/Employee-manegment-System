package com.aadiandjava.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aadiandjava.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

}
