package com.wip.javaconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class JMainClass {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		GreetingService ob1 = (GreetingService)context.getBean("gs2");
		GreetingService ob2 = (GreetingService)context.getBean("gs2");
		System.out.println(ob1.sayHi());
		
		System.out.println(ob1.hashCode());
		System.out.println(ob2.hashCode());
		
		GreetingService ob3 = (GreetingService)context.getBean("gs1");
		GreetingService ob4 = (GreetingService)context.getBean("gs1");
		
		System.out.println(ob3.hashCode());
		System.out.println(ob4.hashCode());

	}

}