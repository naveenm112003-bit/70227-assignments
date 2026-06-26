package com.wip.service;

import java.util.List;

import com.wip.entity.JEmployee;

public interface JEmployeeService {
	public int addEmployee(JEmployee employee);
	public List<JEmployee> getAllEmployees();
	public JEmployee getAEmployee(int id);
	public void updateEmployee(JEmployee employee);
	public void deleteEmployee(int id);

}