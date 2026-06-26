package com.wip.autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.wip.Welcome;

public class AwireMainClass {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("awire.xml");
		
		
		User usr =(User) context.getBean("user");
		System.out.println(usr.getUserName() + " has a " + usr.getCar().getName() +" " + usr.getCar().getModel());
	}
}