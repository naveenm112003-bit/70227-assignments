package com.wip.javaconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

	@Bean(name ="gs1")
	@Scope("prototype")
	public GreetingServiceImpl getGs1() {
		GreetingServiceImpl  gs = new GreetingServiceImpl();
		gs.setGreetMsg("Good Evening");
		return gs;
	}
	@Bean(name ="gs2")
	@Scope("singleton")
	public GreetingServiceImpl getGs2() {
		GreetingServiceImpl  gs = new GreetingServiceImpl("Good Day");
		
		return gs;
	}
	
}