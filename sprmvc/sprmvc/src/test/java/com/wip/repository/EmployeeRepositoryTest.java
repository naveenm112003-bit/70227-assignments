package com.wip.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import com.wip.entity.Employee;

@ExtendWith(MockitoExtension.class)
public class EmployeeRepositoryTest {
	
	@Mock
	private SessionFactory sessionFactory;
	
	@Mock
	private Session session;
	
	@Mock
	private Query query;
	
	@InjectMocks
	private EmployeeRepositoryImpl employeeRepositoryImpl;
	
	
	private Employee employee;
	
	
	@BeforeEach
	public void setUp() {
		employee = new Employee();
		employee.setEid(1);
		employee.setEname("Naveen");
		employee.setEmail("naveen@gmail.com");
		employee.setPassword("1234");
	}
	
	@Test
	public void testCreateEmployee() {
		when(sessionFactory.getCurrentSession()).thenReturn(session);
		employeeRepositoryImpl.createEmployee(employee);
		verify(session,times(1)).save(employee);
		
	}
	
	@Test
	public void testGetAllEmployees() {
		List<Employee> list = new ArrayList<Employee>();
		list.add(employee);
		
		
		when(sessionFactory.getCurrentSession()).thenReturn(session);
		when(session.createQuery("from Employee")).thenReturn(query);
		when(query.list()).thenReturn(list);
		
		List<Employee> empList = employeeRepositoryImpl.getAllEmployees();
		assertEquals(1, empList.size());
		
	}
	
	@Test
	public void testGetAnEmployee() {
		when(sessionFactory.getCurrentSession()).thenReturn(session);
		when(session.createQuery("from Employee where eid=:eid")).thenReturn(query);
		when(query.setParameter("eid",1)).thenReturn(query);
		when(query.uniqueResult()).thenReturn(employee);
		
		Employee emp = employeeRepositoryImpl.getAnEmployee(1);
		assertEquals(employee,emp);
	}
}




