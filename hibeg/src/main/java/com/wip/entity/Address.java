package com.wip.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Address {
	@Id
	public int addrId;
	public int doorNo;
	public String city;
	public int zip;

	@ManyToOne
	@JoinColumn(name = "EID", referencedColumnName = "EID")
	public Employee employee;

	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Address(int addrId, int doorNo, String city, int zip) {
		super();
		this.addrId = addrId;
		this.doorNo = doorNo;
		this.city = city;
		this.zip = zip;
	}

	public int getAddrId() {
		return addrId;
	}

	public void setAddrId(int addrId) {
		this.addrId = addrId;
	}

	public int getDoorNo() {
		return doorNo;
	}

	public void setDoorNo(int doorNo) {
		this.doorNo = doorNo;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getZip() {
		return zip;
	}

	public void setZip(int zip) {
		this.zip = zip;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	@Override
	public String toString() {
		return "Address [addrId=" + addrId + ", doorNo=" + doorNo + ", city=" + city + ", zip=" + zip + "]";
	}

}