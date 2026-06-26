package com.wip.consumerapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wip.consumerapp.entity.Employee;

@RestController
@RequestMapping("/consumer")
public class ConsumerController {
	
	@Autowired
	private EmployeeFeignClient employeeFeignClient;
	
	@GetMapping
	public List<Employee> getData(){
		return employeeFeignClient.getEmployees();
	}

}
