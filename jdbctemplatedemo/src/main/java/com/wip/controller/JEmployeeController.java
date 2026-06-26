package com.wip.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.wip.entity.JEmployee;
import com.wip.service.JEmployeeService;

@RestController
@RequestMapping("/v1/api/employee")
public class JEmployeeController {

	@Autowired
	private JEmployeeService jEmployeeService;

	@GetMapping("/")
	public String sayHello() {
		return "Hellllllll oooooooooo";
	}

	// @RequestMapping(name="/addEmp", method = RequestMethod.POST)
	@PostMapping("/addEmp")
	public ResponseEntity<?> createEmployee(@RequestBody JEmployee employee) {
		System.out.println("************************" + employee);
		int eid = jEmployeeService.addEmployee(employee);
		return ResponseEntity.ok("New Employee with ID " + eid + " created");

	}

	@GetMapping("/listAllEmp")
	public ResponseEntity<List<JEmployee>> getAllEmployees() {

		List<JEmployee> empList = jEmployeeService.getAllEmployees();
		return ResponseEntity.ok().body(empList);

	}

	@PutMapping("/updateEmp")
	public ResponseEntity<?> updateEmployees(@RequestBody JEmployee employee) {

		jEmployeeService.updateEmployee(employee);
		return ResponseEntity.ok("New Employee with ID " + employee.getId() + " updated");

	}

	@DeleteMapping("/deleteEmp/{id}")
	public ResponseEntity<?> deleteEmployees(@PathVariable int id) {

		jEmployeeService.deleteEmployee(id);
		return ResponseEntity.ok("New Employee with ID " + id + " deleted");

	}

	@GetMapping("/getAnEmp/{id}")
	public ResponseEntity<JEmployee> getAnEmployees(@PathVariable int id) {

		JEmployee emp = jEmployeeService.getAEmployee(id);
		return ResponseEntity.ok().body(emp);

	}

}