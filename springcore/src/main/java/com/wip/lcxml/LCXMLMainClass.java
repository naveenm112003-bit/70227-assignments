package com.wip.lcxml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LCXMLMainClass {

	public static void main(String[] args) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("lcxml.xml");
		School sch = (School)context.getBean("school");
		System.out.println(sch);
		
		System.out.println(sch.getDept());
		System.out.println(sch.getAddress());
		
		context.registerShutdownHook();  // gracefull shutdown

	}

}