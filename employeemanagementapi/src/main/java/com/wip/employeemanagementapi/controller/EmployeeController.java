package com.wip.employeemanagementapi.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.wip.employeemanagementapi.dto.EmployeeDto;
import com.wip.employeemanagementapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	
	@PostMapping("/addEmp")
	public ResponseEntity<?> addEmployee(@Valid@RequestBody EmployeeDto employeeDto) {

		EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);

		return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);
	}

	@GetMapping("/allEmp")
	public ResponseEntity<List<EmployeeDto>>
	listAllEmployees() {

		List<EmployeeDto> empList = employeeService.getAllEmployees();

		return new ResponseEntity<>(empList,HttpStatus.OK);
	}

	@GetMapping("/getEmpById/{id}")
	public ResponseEntity<EmployeeDto>
	getEmployee(@PathVariable Long id) {

		EmployeeDto emp = employeeService.getEmployeeById(id);

		return new ResponseEntity<>(emp,HttpStatus.OK);
	}

	@PutMapping("/updateEmp/{id}")
	public ResponseEntity<EmployeeDto>
	updateEmployee(
			@PathVariable Long id,
			@Valid
			@RequestBody EmployeeDto employeeDto) {

		EmployeeDto emp = employeeService.updateEmployee(id, employeeDto);

		return new ResponseEntity<>(emp,HttpStatus.OK);
	}

	@DeleteMapping("/deleteEmp/{id}")
	public ResponseEntity<String>
	deleteEmployee(@PathVariable Long id) {

		employeeService.deleteEmployee(id);

		return new ResponseEntity<>(
				"Employee deleted successfully",
				HttpStatus.OK);
	}
}