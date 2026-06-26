package com.wip.lcanno;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class School  {
	@Value(value = "999")
	private int id;
	@Value("Sabari")
	private String schoolName;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	@Override
	public String toString() {
		return "School [id=" + id + ", schoolName=" + schoolName + "]";
	}

	@PreDestroy
	public void bye() {
		System.out.println("Upto End()");
		
	}

	@PostConstruct
	public void hi() {
		System.out.println("From Start()");
		
	}

}
