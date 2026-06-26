package com.wip.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import com.wip.entity.Employee;
import com.wip.service.EmployeeService;

@ExtendWith(MockitoExtension.class)
public class EmployeeControllerTest {
	
	@Mock
	private EmployeeService employeeService;
	
	@InjectMocks
	private EmployeeController employeeController;
	
	Employee employee;
	
	@BeforeEach
	public void setUp() {
		employee = new Employee();
		employee.setEid(1);
		employee.setEname("Naveen");
		employee.setEmail("naveen@gmail.com");
		employee.setPassword("1234");
	}
	
	@Test
	public void testRegisterPage() {
		ModelAndView mv = employeeController.register();
		assertEquals("register", mv.getViewName());
		
	}
	
	@Test
	public void testLoginPage() {
		ModelAndView mv = employeeController.login();
		assertEquals("login", mv.getViewName());
		
	}
	
	@Test
	public void testSignup() {
		doNothing().when(employeeService).createEmployee(any(Employee.class));	
		
		ModelAndView mv = employeeController.signup("Naveen", "naveen@gmail.com", "1234");
		assertEquals("login", mv.getViewName());
		verify(employeeService, times(1)).createEmployee(any(Employee.class));
		
	}
	
	@Test
	public void testAllEmployees() {
		List<Employee> list = new ArrayList<Employee>();
		list.add(employee);
		when(employeeService.getAllEmployees()).thenReturn(list);
		
		ModelAndView mv = employeeController.allEmployees();
		assertEquals("home", mv.getViewName());
		assertEquals(list, mv.getModel().get("allEmp"));
		
	}
	
}







