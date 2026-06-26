package com.wip.employeemanagementapi.service;

import java.util.List;

import com.wip.employeemanagementapi.dto.EmployeeDto;

public interface EmployeeService {

	public EmployeeDto
	createEmployee(EmployeeDto employeeDto);

	public List<EmployeeDto>
	getAllEmployees();

	public EmployeeDto
	getEmployeeById(Long id);

	public EmployeeDto
	updateEmployee(Long id,
			EmployeeDto employeeDto);

	public void deleteEmployee(Long id);
}