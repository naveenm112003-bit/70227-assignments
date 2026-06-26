package com.wip.xmlconfig;

public class GreetingServiceImpl implements GreetingService {

	private String greetMsg;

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
