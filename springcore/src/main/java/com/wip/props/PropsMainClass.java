package com.wip.props;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PropsMainClass {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("spr-props.xml");
		MyDao md = (MyDao)context.getBean("mydao");
		System.out.println(md.getDbname()+ " " + md.getUname()+ " " + md.getPassword());
	}

}
