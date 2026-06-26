package com.wip.mapped;


import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class SEmployee {

	@Id
	private int id;
	private String name;

	public SEmployee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SEmployee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "SEmployee [id=" + id + ", name=" + name + "]";
	}

}