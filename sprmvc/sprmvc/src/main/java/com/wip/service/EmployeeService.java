package com.wip.service;

import java.util.List;

import com.wip.entity.Employee;

public interface EmployeeService {
	public void createEmployee(Employee employee);
	public List<Employee> getAllEmployees();
	public Employee getAnEmployee(int eid);
	public List<Employee> updateEmployee(Employee employee);
	public List<Employee> deleteEmployee(int eid);
	public Employee getEmployeeByEmail(String email);
}