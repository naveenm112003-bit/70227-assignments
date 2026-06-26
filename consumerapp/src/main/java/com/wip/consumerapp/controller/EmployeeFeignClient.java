package com.wip.consumerapp.controller;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.wip.consumerapp.cb.EmployeeFallback;
import com.wip.consumerapp.entity.Employee;

@FeignClient(name = "employee-service", fallback = EmployeeFallback.class)
public interface EmployeeFeignClient {

	@GetMapping("/employee/listAll")
	List<Employee> getEmployees();
}
