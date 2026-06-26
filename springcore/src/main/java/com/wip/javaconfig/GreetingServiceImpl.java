package com.wip.javaconfig;

public class GreetingServiceImpl implements GreetingService {

	private String greetMsg;

	public GreetingServiceImpl() {
		super();
		// TODO Auto-generated constructor stub
	}

	public GreetingServiceImpl(String greetMsg) {
		super();
		this.greetMsg = greetMsg;
	}

	public String getGreetMsg() {
		return greetMsg;
	}

	public void setGreetMsg(String greetMsg) {
		this.greetMsg = greetMsg;
	}

	@Override
	public String sayHi() {
		return "Hello !! " + greetMsg;

	}

}