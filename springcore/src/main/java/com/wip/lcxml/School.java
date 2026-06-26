package com.wip.lcxml;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class School implements InitializingBean, DisposableBean {

	private int id;
	private String schoolName;
	private List<String> dept;
	private Map<Integer, String> address;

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

	public List<String> getDept() {
		return dept;
	}

	public void setDept(List<String> dept) {
		this.dept = dept;
	}

	public Map<Integer, String> getAddress() {
		return address;
	}

	public void setAddress(Map<Integer, String> address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "School [id=" + id + ", schoolName=" + schoolName + ", dept=" + dept + ", address=" + address + "]";
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("From destroy");

	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("From After propertiesset");

	}

}