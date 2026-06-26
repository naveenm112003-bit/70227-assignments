package com.wip.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wip.entity.Employee;
import com.wip.repository.EmployeeRepository;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public void createEmployee(Employee employee) {
		employeeRepository.createEmployee(employee);
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		  
		return employeeRepository.getAllEmployees();
	}

	@Override
	public Employee getAnEmployee(int eid) {
		
		return employeeRepository.getAnEmployee(eid);
	}

	@Override
	public List<Employee> updateEmployee(Employee employee) {
		
		return employeeRepository.updateEmployee(employee);
	}

	@Override
	public List<Employee> deleteEmployee(int eid) {
		
		return employeeRepository.deleteEmployee(eid);
	}

	@Override
	public Employee getEmployeeByEmail(String email) {
		
		return employeeRepository.getEmployeeByEmail(email);
	}

}