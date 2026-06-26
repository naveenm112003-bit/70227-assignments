package com.wip.autowiring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//@Configuration
@Component
public class Car {
	@Value("Audi")
	private String name;
	@Value("A6")
	private String model;
	
	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Car(String name, String model) {
		super();
		this.name = name;
		this.model = model;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		System.out.println("Setting Name for Car");
		this.name = name;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	@Override
	public String toString() {
		return "Car [name=" + name + ", model=" + model + "]";
	}

}