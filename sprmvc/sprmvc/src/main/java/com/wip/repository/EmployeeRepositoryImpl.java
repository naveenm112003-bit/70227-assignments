package com.wip.repository;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.wip.entity.Employee;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

	@Autowired
	private SessionFactory sessionFactory;

	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}

	@Override
	public void createEmployee(Employee employee) {

		getSession().save(employee);
		System.out.println("Employee Added Sucessfully!!!");
	}

	@Override
	public List<Employee> getAllEmployees() {
		Query qry = getSession().createQuery("from Employee");
		List<Employee> empList = qry.list();

		System.out.println("All Employee --- " + empList);

		return empList;
	}

	@Override
	public Employee getAnEmployee(int eid) {
		Query qry = getSession().createQuery("from Employee where eid=:eid");
		qry.setParameter("eid", eid);
		Employee emp =  (Employee) qry.uniqueResult();
		System.out.println("Employee fetched using eid : " + emp);
		return emp;
	}

	@Override
	public List<Employee> updateEmployee(Employee employee) {
		Query<Employee> qry = getSession().createQuery("update Employee set ename=:ename,email=:email,password=:pass where eid=:eid");
		qry.setParameter("ename",employee.getEname());
		qry.setParameter("email",employee.getEmail());
		qry.setParameter("pass",employee.getPassword());
		qry.setParameter("eid",employee.getEid());
		int noofrows= qry.executeUpdate();
		if(noofrows > 0) {
			System.out.println("Updated " + employee.getEid() + " successfully !!!");
		}
		return getAllEmployees();
	}

	@Override
	public List<Employee> deleteEmployee(int eid) {
		Query qry = getSession().createQuery("delete from Employee where eid=:eid");
		qry.setParameter("eid", eid);
		int noofrows= qry.executeUpdate();
		if(noofrows > 0) {
			System.out.println("Deleted " + eid + " successfully !!!");
		}
		return getAllEmployees();
	}

	@Override
	public Employee getEmployeeByEmail(String email) {
		Query qry = getSession().createQuery("from Employee where email=:email");
		qry.setParameter("email", email);
		Employee emp =  (Employee) qry.uniqueResult();
		System.out.println("Employee fethed using email : " + emp);
		return emp;
	}

}