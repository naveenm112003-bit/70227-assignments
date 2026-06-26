package com.wip.annoconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AnnMainClass {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("annoconfig.xml");
		GreetingService gs = (GreetingService)context.getBean("greetingServiceImpl");
		System.out.println(gs.sayHi());


	}

}
