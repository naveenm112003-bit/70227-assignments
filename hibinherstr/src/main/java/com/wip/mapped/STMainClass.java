package com.wip.mapped;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class STMainClass {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session=   sf.openSession();
		
		Transaction txn = session.beginTransaction();
	
//		SEmployee se = new SEmployee();
//		se.setId(111);
//		se.setName("Sanjai");
		
		FullTimeEmployee fte = new FullTimeEmployee();
		fte.setId(121);
		fte.setName("Ravi");
		fte.setSalary(30000);
		
		PartTimeEmployee pte = new PartTimeEmployee();
		pte.setId(131);
		pte.setName("Raj");
		pte.setHourlyRate(3000);
		
//		session.save(se);
		session.save(fte);
		session.save(pte);
		
//	System.out.println(se);
		System.out.println(fte);
		System.out.println(pte);
		txn.commit();
		System.out.println("Emp created with Table Per Class Inheritance Stratergy");
		
	}

}