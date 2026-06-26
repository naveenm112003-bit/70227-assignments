package com.wip.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.wip.entity.Employee;
import com.wip.service.EmployeeService;

@Controller
public class EmployeeController {

	Employee emp;
	@Autowired
	private EmployeeService employeeService;

	@RequestMapping(value = "/registerpage", method = RequestMethod.GET)
	public ModelAndView register() {

		return new ModelAndView("register");
	}

	@RequestMapping(value = "/loginpage", method = RequestMethod.GET)
	public ModelAndView login() {

		return new ModelAndView("login");
	}

	@RequestMapping(value = "/addEmp", method = RequestMethod.POST)
	public ModelAndView signup(@RequestParam("txtename") String name, @RequestParam("txtemail") String email,
			@RequestParam("txtpass") String pass

	) {
		System.out.println(name + " -- " + email + " -- " + pass);
		emp = new Employee();
		emp.setEname(name);
		emp.setEmail(email);
		emp.setPassword(pass);

		employeeService.createEmployee(emp);
		return new ModelAndView("login");
	}

	@RequestMapping(value = "/signin", method = RequestMethod.POST)
	public ModelAndView signin(@RequestParam("txtemail") String email) {
		Employee emp = employeeService.getEmployeeByEmail(email);
		if (emp == null) {
			ModelAndView mv = new ModelAndView("login");
			mv.addObject("NOTIFICATION", "Employee doesnt exist");
			return mv;
		} else {
			return allEmployees();
		}

	}

	public ModelAndView allEmployees() {
		List<Employee> empList = employeeService.getAllEmployees();
		ModelAndView mv = new ModelAndView("home");
		mv.addObject("allEmp", empList);
		return mv;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.GET)
	public ModelAndView deleteEmp(Employee emp) {
		List<Employee> empList = employeeService.deleteEmployee(emp.getEid());
		ModelAndView mv = new ModelAndView("home");
		mv.addObject("allEmp", empList);
		return mv;
	}

	@RequestMapping(value = "/edit", method = RequestMethod.GET)
	public ModelAndView editEmp(Employee emp) {

		ModelAndView mv = new ModelAndView("edit");
		return mv;
	}

	@RequestMapping(value = "/updateEmp", method = RequestMethod.POST)
	public ModelAndView updateEmp(@ModelAttribute(name = "employee") Employee emp, Model model) {

		if (emp.getEid() == 0) {
			System.out.println("Employee ID is missing. Update Failed");
			ModelAndView mv = new ModelAndView("edit");
			mv.addObject("NOTIFICATION", "Employee ID is missing. Cannot Update");
			return mv;
		}
		List<Employee> empList = employeeService.updateEmployee(emp);
		ModelAndView mv = new ModelAndView("home");
		mv.addObject("allEmp", empList);
		return mv;

	}
}