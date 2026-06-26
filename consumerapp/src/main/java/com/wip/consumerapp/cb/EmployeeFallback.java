package com.wip.consumerapp.cb;

import java.util.List;

import org.springframework.stereotype.Component;

import com.wip.consumerapp.controller.EmployeeFeignClient;
import com.wip.consumerapp.entity.Employee;

@Component
public class EmployeeFallback implements EmployeeFeignClient {

	public List<Employee> getEmployees() {
		Employee e = new Employee(0L, "Emp-Service DOWN", "NA", null);
		return List.of(e);
	}
}
