package com.wip.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.*;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.query.criteria.JpaCriteriaQuery;
import org.hibernate.query.criteria.JpaRoot;

import com.wip.entity.Address;
import com.wip.entity.Department;
import com.wip.entity.Employee;

import jakarta.persistence.criteria.Predicate;

public class EmployeeController {
	
	SessionFactory sf = new Configuration().configure().buildSessionFactory();
	Session session=   sf.openSession();
	Transaction txn;
	Employee emp;
	Department dept;
	List<Address> addrList;
	Address addr;
	Scanner sc = new Scanner(System.in);
	
	public void addEmployee() {
		txn = session.beginTransaction();
		emp = new Employee();
		dept = new Department();
		
		System.out.println("Enter Did :");
		int did = sc.nextInt();
		dept.setDid(did);
		System.out.println("Enter Dname :");
		String dname = sc.next();
		dept.setDname(dname);
		
		addr = new Address();
		System.out.println("Enter Address id :");
		int aid = sc.nextInt();
		addr.setAddrId(aid);
		System.out.println("Enter Door No :");
		int doorno = sc.nextInt();
		addr.setDoorNo(doorno);
		System.out.println("Enter City :");
		String city = sc.next();
		addr.setCity(city);
		System.out.println("Enter Zipcode :");
		int zip = sc.nextInt();
		addr.setZip(zip);
		addrList = new ArrayList<Address>();
		
		
		
		System.out.println("Enter Eid :");
		int eid = sc.nextInt();
		emp.setEid(eid);
		System.out.println("Enter Ename :");
		String ename = sc.next();
		emp.setEname(ename);
		
		emp.setDept(dept);
		emp.setAddress(addrList);
		
		addr.setEmployee(emp);
		
		session.save(addr);
		session.save(dept);
		session.save(emp);		
		txn.commit();
		System.out.println("Employee Added Successfully!!!");
		
	}
	
	public void viewEmployee() {
		Query qry = session.createQuery("from Employee");
		List<Employee> empList = qry.list();
		Iterator<Employee> i =  empList.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
	}
	
	public void getEmployeeById() {
		System.out.println("Enter Eid :");
		int emid = sc.nextInt();
		Query qry = session.createNamedQuery("GET_EMP_BY_ID")
				    .setParameter("id", emid);
		Employee emp = (Employee)qry.uniqueResult();   
		if(emp !=null) {
			System.out.println(emp);
		}else {
			System.out.println("Employee Not found...");
		}	
		
	}
	
	public void getEmpByIdUsingCriteria() {
		System.out.println("Enter Eid :");
		int emid = sc.nextInt();
		
		HibernateCriteriaBuilder builder = session.getFactory().getCriteriaBuilder();
		JpaCriteriaQuery<Employee> query = builder.createQuery(Employee.class);
		JpaRoot<Employee> root = query.from(Employee.class);
		query.select(root);
		
		Predicate pre =  builder.equal(root.get("id"),emid);
		query.select(root).where(pre);
		Employee emp = session.createQuery(query).uniqueResult();
		if(emp !=null) {
			System.out.println(emp);
		}else {
			System.out.println("Employee Not found...");
		}	
		
	}
	
}