package com.wip.lcanno;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LCAnnoMainClass {

	public static void main(String[] args) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("lcanno.xml");
		School sch = (School)context.getBean("school");
		System.out.println(sch);
		
		context.registerShutdownHook();  // gracefull shutdown

	}

}