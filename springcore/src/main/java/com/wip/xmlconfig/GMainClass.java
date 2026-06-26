package com.wip.xmlconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class GMainClass {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("xmlconfig.xml");
		GreetingService gs = (GreetingService)context.getBean("gs");
		System.out.println(gs.sayHi());

	}

}
