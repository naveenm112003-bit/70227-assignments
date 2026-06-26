package com.wip.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wip.entity.JEmployee;
import com.wip.repository.JEmployeeRepository;

@Service
public class JEmployeeServiceImpl implements JEmployeeService{

	@Autowired
	private JEmployeeRepository jEmployeeRepository;
	
	@Override
	public int addEmployee(JEmployee employee) {
		
		return jEmployeeRepository.addEmployee(employee);
	}

	@Override
	public List<JEmployee> getAllEmployees() {
		
		return jEmployeeRepository.getAllEmployees();
	}

	@Override
	public JEmployee getAEmployee(int id) {
		
		return jEmployeeRepository.getAEmployee(id);
	}

	@Override
	public void updateEmployee(JEmployee employee) {
		jEmployeeRepository.updateEmployee(employee);
	}

	@Override
	public void deleteEmployee(int id) {
		jEmployeeRepository.deleteEmployee(id);
		
	}

}