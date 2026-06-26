package com.wip.repository;

import java.util.List;

import com.wip.entity.JEmployee;

public interface JEmployeeRepository {

	public int addEmployee(JEmployee employee);
	public List<JEmployee> getAllEmployees();
	public JEmployee getAEmployee(int id);
	public void updateEmployee(JEmployee employee);
	public void deleteEmployee(int id);
	
	
}