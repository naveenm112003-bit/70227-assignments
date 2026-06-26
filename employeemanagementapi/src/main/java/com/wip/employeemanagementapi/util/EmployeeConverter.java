package com.wip.employeemanagementapi.util;

import com.wip.employeemanagementapi.dto.EmployeeDto;
import com.wip.employeemanagementapi.entity.Employee;

public class EmployeeConverter {

	public static EmployeeDto
	toDto(Employee employee) {

		EmployeeDto dto =
				new EmployeeDto();

		dto.setId(employee.getId());
		dto.setName(employee.getName());
		dto.setEmail(employee.getEmail());
		dto.setSalary(employee.getSalary());
		dto.setDepartment(
				employee.getDepartment());
		dto.setAge(employee.getAge());

		return dto;
	}

	public static Employee
	toEntity(EmployeeDto dto) {

		Employee employee =
				new Employee();

		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setSalary(dto.getSalary());
		employee.setDepartment(
				dto.getDepartment());
		employee.setAge(dto.getAge());

		return employee;
	}
}