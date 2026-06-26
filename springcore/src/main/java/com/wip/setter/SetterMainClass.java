package com.wip.setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.wip.Welcome;

public class SetterMainClass {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("setter.xml");
		Car car =(Car) context.getBean("carr");
		System.out.println(car);
		User usr =(User) context.getBean("user");
		System.out.println(usr.getUserName() + " has a " + usr.getCar().getName() +" " + usr.getCar().getModel());
	}

}
